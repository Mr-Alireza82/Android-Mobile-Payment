package com.fanavacard.mobile.features.card.presentation.model.valueObject

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel


@Immutable
data class BalanceUiModel(
    val label: String,
    val value: String,
    val currency: CurrencyUiModel
)
