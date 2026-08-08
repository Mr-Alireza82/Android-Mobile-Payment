package com.fanavacard.mobile.features.card.presentation.addCard.viewmodel

import androidx.lifecycle.viewModelScope
import com.fanavacard.mobile.core.bank.presentation.mapper.displayName
import com.fanavacard.mobile.core.mvi.MviViewModel
import com.fanavacard.mobile.features.card.application.usecase.AddCardUseCase
import com.fanavacard.mobile.features.card.application.usecase.DetectBankUseCase
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.policy.BankIdentificationPolicy
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardEvent
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardIntent
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardState
import com.fanavacard.mobile.features.card.presentation.addCard.validation.AddCardFieldValidation
import com.fanavacard.mobile.features.card.presentation.addCard.validation.isReady
import com.fanavacard.mobile.features.card.presentation.addCard.validation.liveErrorMessage
import com.fanavacard.mobile.features.card.presentation.addCard.validation.sanitizeDigits
import com.fanavacard.mobile.features.card.presentation.addCard.validation.submitErrorMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddCardViewModel @Inject constructor(
    private val detectCardBank: DetectBankUseCase,
    private val addCard: AddCardUseCase
) : MviViewModel<AddCardState, AddCardIntent, AddCardEvent, AddCardPartialChange>(
    initialState = AddCardState(),
    reducer = AddCardReducer
) {

    override fun onIntent(intent: AddCardIntent) {
        when (intent) {

            is AddCardIntent.CardNumberChanged -> onCardNumberChanged(intent.number)

            is AddCardIntent.ExpireMonthChange -> onExpireMonthChanged(intent.month)

            is AddCardIntent.ExpireYearChange -> onExpireYearChanged(intent.year)

            is AddCardIntent.TitleChange ->
                reduce(AddCardPartialChange.TitleChanged(intent.title))

            is AddCardIntent.DefaultCardChange ->
                reduce(AddCardPartialChange.DefaultChanged(intent.default))

            AddCardIntent.AddCardClicked -> onAddCardClicked()
        }
    }

    private fun onCardNumberChanged(raw: String) {

        val number = raw.sanitizeDigits(maxLength = 16)
        val validation = AddCardFieldValidation.cardNumber(number)

        reduce(
            AddCardPartialChange.CardNumberChanged(
                number = number,
                error = validation.liveErrorMessage(),
                isReady = validation.isReady
            )
        )

        if (number.length == BankIdentificationPolicy.PAN_PREFIX_LENGTH) {
            viewModelScope.launch {
                reduce(AddCardPartialChange.BankDetected(detectCardBank(number)))
            }
        }
    }

    private fun onExpireMonthChanged(raw: String) {

        val month = raw.sanitizeDigits(maxLength = 2)
        val validation = AddCardFieldValidation.expireMonth(month)

        reduce(
            AddCardPartialChange.ExpireMonthChanged(
                month = month,
                error = validation.liveErrorMessage(),
                isReady = validation.isReady
            )
        )
    }

    private fun onExpireYearChanged(raw: String) {

        val year = raw.sanitizeDigits(maxLength = 2)
        val validation = AddCardFieldValidation.expireYear(year)

        reduce(
            AddCardPartialChange.ExpireYearChanged(
                year = year,
                error = validation.liveErrorMessage(),
                isReady = validation.isReady
            )
        )
    }

    private fun onAddCardClicked() {

        val current = state.value

        val cardNumberValidation = AddCardFieldValidation.cardNumber(current.cardNumber)
        val monthValidation = AddCardFieldValidation.expireMonth(current.expireMonth)
        val yearValidation = AddCardFieldValidation.expireYear(current.expireYear)

        val isValid = cardNumberValidation.isReady && monthValidation.isReady && yearValidation.isReady

        if (!isValid) {
            reduce(
                AddCardPartialChange.ValidationFailed(
                    cardNumberError = cardNumberValidation.submitErrorMessage(),
                    expireMonthError = monthValidation.submitErrorMessage(),
                    expireYearError = yearValidation.submitErrorMessage()
                )
            )
            return
        }

        // Optional field — falls back to the detected bank's name when left blank.
        val title = current.title.ifBlank { current.bank.displayName() }

        val card = CardRegistration(
            bank = current.bank,
            cardNumber = CardNumber(current.cardNumber),
            expireDate = CardExpireDate(
                year = 2000 + current.expireYear.toInt(),
                month = current.expireMonth.padStart(2, '0').toInt()
            ),
            ownerName = CardOwnerName(title),
            defaultCard = current.isDefault
        )

        viewModelScope.launch {

            reduce(AddCardPartialChange.Submitting)

            runCatching { addCard(card) }
                .onSuccess {
                    reduce(AddCardPartialChange.SubmissionFinished)
                    sendEvent(AddCardEvent.CardAdded(card))
                }
                .onFailure { throwable ->
                    reduce(AddCardPartialChange.SubmissionFinished)
                    sendEvent(AddCardEvent.ShowMessage(throwable.message ?: "ذخیره کارت با خطا مواجه شد"))
                }
        }
    }
}
