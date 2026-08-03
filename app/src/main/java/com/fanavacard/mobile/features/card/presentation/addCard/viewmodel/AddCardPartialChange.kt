package com.fanavacard.mobile.features.card.presentation.addCard.viewmodel

import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

/** VM-only — never exposed to the UI. */
sealed interface AddCardPartialChange {

    data class NewCardNumber(val number: String) : AddCardPartialChange

    data class BankDetected(val bank: Bank) : AddCardPartialChange
}
