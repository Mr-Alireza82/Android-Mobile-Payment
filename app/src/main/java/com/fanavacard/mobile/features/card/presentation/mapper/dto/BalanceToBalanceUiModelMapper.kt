package com.fanavacard.mobile.features.card.presentation.mapper.dto

import com.fanavacard.mobile.core.money.domain.model.valueObject.Currency
import com.fanavacard.mobile.core.money.presentation.mapper.dto.CurrencyUiMapper
import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel
import com.fanavacard.mobile.features.card.domain.model.valueObject.Balance
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiModel
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiState

fun Balance.toBalanceUiModelMapper(
    balance: BalanceUiState = BalanceUiState.Hidden,
    isFavorite: Boolean = false
): BalanceUiModel = BalanceUiModel(
    label = "Balance",
    value = amount.toString(),
    currency = runCatching { Currency.valueOf(currencyCode) }
        .map(CurrencyUiMapper::map)
        .getOrElse {
            // Unknown/unsupported ISO code — degrade gracefully instead of crashing the mapper.
            CurrencyUiModel(code = currencyCode, displayName = currencyCode, icon = null)
        }
)
