package com.fanavacard.mobile.features.service.presentation.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

@Immutable
data class ServiceState(
    val cardNumber: String = "",
    val bank: Bank = Bank.UNKNOWN
)
