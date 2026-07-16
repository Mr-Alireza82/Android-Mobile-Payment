package com.fanavacard.mobile.core.money.domain.policy

import com.fanavacard.mobile.core.money.domain.model.valueObject.Currency
import com.fanavacard.mobile.core.money.domain.model.valueObject.RoundingMode

object CurrencyPolicy {

    fun rounding(currency: Currency): RoundingMode =
        when (currency) {
            Currency.BTC -> RoundingMode.DOWN
            Currency.JPY -> RoundingMode.HALF_UP
            else -> RoundingMode.HALF_UP
        }
}
