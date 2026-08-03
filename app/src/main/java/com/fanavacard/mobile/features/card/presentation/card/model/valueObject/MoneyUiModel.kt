package com.fanavacard.mobile.features.card.presentation.card.model.valueObject

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel

@Immutable
data class MoneyUiModel(
    val label: String,
    val amount: String,
    val currency: CurrencyUiModel
)
