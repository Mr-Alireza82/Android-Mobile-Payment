package com.fanavacard.mobile.features.card.presentation.addCard.viewmodel

import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

/** VM-only — never exposed to the UI. */
sealed interface AddCardPartialChange {

    data class CardNumberChanged(
        val number: String,
        val error: String?,
        val isReady: Boolean
    ) : AddCardPartialChange

    data class BankDetected(val bank: Bank) : AddCardPartialChange

    data class ExpireMonthChanged(
        val month: String,
        val error: String?,
        val isReady: Boolean
    ) : AddCardPartialChange

    data class ExpireYearChanged(
        val year: String,
        val error: String?,
        val isReady: Boolean
    ) : AddCardPartialChange

    data class TitleChanged(val title: String) : AddCardPartialChange

    data class DefaultChanged(val default: Boolean) : AddCardPartialChange

    /** Surfaces every field's current validity at once — used on a submit attempt. */
    data class ValidationFailed(
        val cardNumberError: String?,
        val expireMonthError: String?,
        val expireYearError: String?
    ) : AddCardPartialChange

    data object Submitting : AddCardPartialChange

    data object SubmissionFinished : AddCardPartialChange
}
