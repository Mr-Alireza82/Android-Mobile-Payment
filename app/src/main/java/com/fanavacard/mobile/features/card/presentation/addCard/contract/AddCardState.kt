package com.fanavacard.mobile.features.card.presentation.addCard.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

@Immutable
data class AddCardState(
    val cardNumber: String = "",
    val bank: Bank = Bank.UNKNOWN
)
