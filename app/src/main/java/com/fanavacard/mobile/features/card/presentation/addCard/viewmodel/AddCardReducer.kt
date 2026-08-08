package com.fanavacard.mobile.features.card.presentation.addCard.viewmodel

import com.fanavacard.mobile.core.mvi.Reducer
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardState

object AddCardReducer : Reducer<AddCardState, AddCardPartialChange> {

    override fun reduce(
        state: AddCardState,
        change: AddCardPartialChange
    ): AddCardState =
        when (change) {

            is AddCardPartialChange.CardNumberChanged ->
                state.copy(
                    cardNumber = change.number,
                    cardNumberError = change.error,
                    isCardNumberReady = change.isReady
                )

            is AddCardPartialChange.BankDetected ->
                state.copy(bank = change.bank)

            is AddCardPartialChange.ExpireMonthChanged ->
                state.copy(
                    expireMonth = change.month,
                    expireMonthError = change.error,
                    isExpireMonthReady = change.isReady
                )

            is AddCardPartialChange.ExpireYearChanged ->
                state.copy(
                    expireYear = change.year,
                    expireYearError = change.error,
                    isExpireYearReady = change.isReady
                )

            is AddCardPartialChange.TitleChanged ->
                state.copy(title = change.title)

            is AddCardPartialChange.DefaultChanged ->
                state.copy(isDefault = change.default)

            is AddCardPartialChange.ValidationFailed ->
                state.copy(
                    cardNumberError = change.cardNumberError,
                    expireMonthError = change.expireMonthError,
                    expireYearError = change.expireYearError
                )

            AddCardPartialChange.Submitting ->
                state.copy(isSubmitting = true)

            AddCardPartialChange.SubmissionFinished ->
                state.copy(isSubmitting = false)
        }
}
