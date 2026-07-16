package com.fanavacard.mobile.features.card.presentation.mapper.dto

import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.valueObject.Balance
import com.fanavacard.mobile.features.card.presentation.model.aggregate.CardUiModel
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiModel
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiState

fun Balance.toBalanceUiModelMapper(
    balance: BalanceUiState = BalanceUiState.Hidden,
    isFavorite: Boolean = false
): BalanceUiModel = BalanceUiModel(
    label = "Balance",
    value = amount.toString(),
    currency = CurrencyUiModel(
        code = currencyCode,
        displayName = ,
        icon =
    )
)
