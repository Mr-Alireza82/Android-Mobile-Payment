package com.fanavacard.mobile.features.home.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import com.fanavacard.mobile.core.mvi.MviViewModel
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.usecase.GetCardBalanceUseCase
import com.fanavacard.mobile.features.card.domain.usecase.ObserveCardsUseCase
import com.fanavacard.mobile.features.card.presentation.mapper.dto.toBalanceUiModelMapper
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.home.presentation.contract.HomeEvent
import com.fanavacard.mobile.features.home.presentation.contract.HomeIntent
import com.fanavacard.mobile.features.home.presentation.contract.HomeState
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

            is HomeIntent.PageChanged ->
                reduce(HomePartialChange.PageSelected(intent.index))

            is HomeIntent.ToggleBalance ->
                onToggleBalance(intent.id)

            is HomeIntent.ShareCard ->
                sendEvent(HomeEvent.ShareCard(intent.id))

            is HomeIntent.MoreClicked ->
                sendEvent(HomeEvent.ShowCardMenu(intent.id))

            HomeIntent.AddCardClicked ->
                sendEvent(HomeEvent.NavigateToAddCard)

            HomeIntent.Retry ->
                observeCards()
        }
    }

    private fun observeCards() {
        observeCardsJob?.cancel()
        observeCardsJob = observeCardsUseCase()
            .onStart { reduce(HomePartialChange.Loading) }
            .onEach { cards -> reduce(HomePartialChange.CardsLoaded(cards, balanceStates.toMap())) }
            .catch { throwable -> reduce(HomePartialChange.LoadFailed(throwable.toUserMessage())) }
            .launchIn(viewModelScope)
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
                .onSuccess { balance -> updateBalance(id, BalanceUiState.Visible(balance.toBalanceUiModelMapper())) }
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
