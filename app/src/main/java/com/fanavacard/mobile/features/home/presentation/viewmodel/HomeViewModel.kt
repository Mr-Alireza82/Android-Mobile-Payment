package com.fanavacard.mobile.features.home.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import com.fanavacard.mobile.core.mvi.MviViewModel
import com.fanavacard.mobile.features.card.application.usecase.GetCardBalanceUseCase
import com.fanavacard.mobile.features.card.application.usecase.ObserveCardsUseCase
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName
import com.fanavacard.mobile.features.card.presentation.card.dto.toMoneyUiModel
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.home.presentation.contract.CardIntent
import com.fanavacard.mobile.features.home.presentation.contract.HomeEvent
import com.fanavacard.mobile.features.home.presentation.contract.HomeIntent
import com.fanavacard.mobile.features.home.presentation.contract.HomeState
import com.fanavacard.mobile.features.service.presentation.contract.ServiceIntent
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val observeCardsUseCase: ObserveCardsUseCase,
    private val getCardBalanceUseCase: GetCardBalanceUseCase
) : MviViewModel<HomeState, HomeIntent, HomeEvent, HomePartialChange>(
    initialState = HomeState(),
    reducer = HomeReducer
) {

    private val balanceStates = mutableMapOf<CardId, BalanceUiState>()
    private var observeCardsJob: Job? = null

    init {
        observeCards()
    }

    override fun onIntent(intent: HomeIntent) {
        when (intent) {

            is HomeIntent.Card ->
                when (val cardIntent = intent.card) {

                    is CardIntent.PageChanged ->
                        reduce(HomePartialChange.PageSelected(cardIntent.index))

                    is CardIntent.ToggleBalance ->
                        onToggleBalance(cardIntent.id)

                    is CardIntent.ShareCard ->
                        sendEvent(HomeEvent.ShareCard(cardIntent.id))

                    is CardIntent.MoreClicked ->
                        sendEvent(HomeEvent.ShowCardMenu(cardIntent.id))

                    CardIntent.AddCardClicked ->
                        sendEvent(HomeEvent.NavigateToAddCard)

                    CardIntent.Retry ->
                        observeCards()
                }

            is HomeIntent.Service -> {
                when (val serviceIntent = intent.service) {

                    is ServiceIntent.OnBackClicked -> {}

                    is ServiceIntent.MoreClicked ->
                        sendEvent(HomeEvent.ShowMoreMenu)

                    is ServiceIntent.CardClicked ->
                        sendEvent(HomeEvent.NavigateToKahroba)
                }
            }
        }
    }

    private fun observeCards() {
        observeCardsJob?.cancel()
        observeCardsJob = observeCardsUseCase()
            .onStart { reduce(HomePartialChange.Loading) }
            .onEach { cards ->

                reduce(
                    HomePartialChange.CardsLoaded(
                        cards,
                        balanceStates.toMap()
                    )
                )
            }
            .catch { throwable -> reduce(HomePartialChange.LoadFailed(throwable.toUserMessage())) }
            .launchIn(viewModelScope)
    }

    private fun observeServices() {
        val services = listOf(
            ServiceUiModel(
                id = CardId(0),
                label = "Kahroba",
                icon = CardNumber("6037991234567890"),
                expireDate = CardExpireDate(2028, 12),
                ownerName = CardOwnerName("John Doe")
            ),
            CardRegistration(
                bank = Bank.MELLI,
                cardNumber = CardNumber("6037999876543210"),
                expireDate = CardExpireDate(2027, 10),
                ownerName = CardOwnerName("Jane Smith")
            ),
    }

    private fun onToggleBalance(id: CardId) {
        when (balanceStates[id] ?: BalanceUiState.Hidden) {
            is BalanceUiState.Visible, BalanceUiState.Loading -> updateBalance(id, BalanceUiState.Hidden)
            BalanceUiState.Hidden, is BalanceUiState.Error -> loadBalance(id)
        }
    }

    private fun loadBalance(id: CardId) {
        updateBalance(id, BalanceUiState.Loading)

        viewModelScope.launch {
            getCardBalanceUseCase(id)
                .onSuccess { balance -> updateBalance(id, BalanceUiState.Visible(balance.toMoneyUiModel("Balance"))) }
                .onFailure { throwable -> updateBalance(id, BalanceUiState.Error(throwable.toUserMessage())) }
        }
    }

    private fun updateBalance(id: CardId, balance: BalanceUiState) {
        balanceStates[id] = balance
        reduce(HomePartialChange.BalanceChanged(id, balance))
    }
}

private fun Throwable.toUserMessage(): String =
    message ?: "Something went wrong. Please try again." // swap for your existing error-mapping utility if you have one
