package com.fanavacard.mobile.features.card.presentation.card.dto

import com.fanavacard.mobile.core.common.util.groupDigits
import com.fanavacard.mobile.core.money.domain.model.valueObject.Money
import com.fanavacard.mobile.core.money.presentation.mapper.dto.CurrencyUiMapper
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.MoneyUiModel

fun Money.toMoneyUiModel(
    label: String
): MoneyUiModel =
    MoneyUiModel(
        label = label,
        amount = amount.toPlainString().groupDigits(),
        currency = CurrencyUiMapper.map(currency)
    )
