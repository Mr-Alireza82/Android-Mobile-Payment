package com.fanavacard.mobile.core.money.domain.policy

import com.fanavacard.mobile.core.money.domain.model.valueObject.Currency
import com.fanavacard.mobile.core.money.domain.model.valueObject.RoundingMode
import java.math.BigDecimal
import java.math.RoundingMode as JavaRounding

/**
 * Strategy for rounding a Money amount to a target scale.
 *
 * ISO 4217 only standardizes fraction digits per currency, not rounding
 * mode — rounding mode is a business decision. This interface makes that
 * decision an explicit, swappable object instead of a fixed per-currency
 * fact, so different contexts (ledger, display, fee truncation, regulatory
 * reporting) can each choose their own rule without touching Currency.
 */
fun interface RoundingPolicy {
    fun apply(amount: BigDecimal, currency: Currency): BigDecimal

    companion object {

        /** Banker's rounding — the conventional default for fiat ledger amounts. */
        val HalfEven = RoundingPolicy { amount, currency ->
            amount.setScale(currency.fractionDigits, JavaRounding.HALF_EVEN)
        }

        /** Truncates instead of rounding — the conventional default for crypto balances. */
        val Truncate = RoundingPolicy { amount, currency ->
            amount.setScale(currency.fractionDigits, JavaRounding.DOWN)
        }

        /** Picks HalfEven for fiat and Truncate for crypto. Used when no policy is specified. */
        val CurrencyDefault = RoundingPolicy { amount, currency ->
            if (currency.isCrypto) Truncate.apply(amount, currency)
            else HalfEven.apply(amount, currency)
        }

        /** Builds a policy from an explicit RoundingMode, at the currency's own fraction digits. */
        fun of(mode: RoundingMode): RoundingPolicy =
            RoundingPolicy { amount, currency -> amount.setScale(currency.fractionDigits, mode.java) }
    }
}
