package com.fanavacard.mobile.features.card.presentation.addCard.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

@Immutable
data class AddCardState(
    val bank: Bank = Bank.UNKNOWN,

    val cardNumber: String = "",
    val cardNumberError: String? = null,
    val isCardNumberReady: Boolean = false,

    val expireMonth: String = "",
    val expireMonthError: String? = null,
    val isExpireMonthReady: Boolean = false,

    val expireYear: String = "",
    val expireYearError: String? = null,
    val isExpireYearReady: Boolean = false,

    // Optional — deliberately no error/ready tracking (see AddCardFieldValidation);
    // an empty title just falls back to the bank's name at submit time.
    val title: String = "",

    val isDefault: Boolean = false,

    val isSubmitting: Boolean = false
) {
    val isCardNumberError: Boolean get() = cardNumberError != null
    val isExpireMonthError: Boolean get() = expireMonthError != null
    val isExpireYearError: Boolean get() = expireYearError != null
}
