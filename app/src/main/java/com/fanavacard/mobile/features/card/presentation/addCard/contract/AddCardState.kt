package com.fanavacard.mobile.features.card.presentation.addCard.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

@Immutable
data class AddCardState(
    val bank: Bank = Bank.UNKNOWN,
    val cardNumber: String = "",
    val expireMonth: String = "",
    val expireYear: String = "",
    val title: String = "",
)
