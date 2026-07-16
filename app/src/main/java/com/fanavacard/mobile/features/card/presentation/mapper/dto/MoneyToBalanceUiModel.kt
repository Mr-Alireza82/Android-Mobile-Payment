package com.fanavacard.mobile.features.card.presentation.mapper.dto

import com.fanavacard.mobile.core.common.util.groupDigits
import com.fanavacard.mobile.core.money.domain.model.valueObject.Money
import com.fanavacard.mobile.core.money.presentation.mapper.dto.CurrencyUiMapper
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiModel

fun Money.toBalanceUiModel(
    label: String
): BalanceUiModel =
    BalanceUiModel(
        label = label,
        value = amount.toPlainString().groupDigits(),
        currency = CurrencyUiMapper.map(currency)
    )
