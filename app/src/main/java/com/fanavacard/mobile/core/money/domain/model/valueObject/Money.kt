package com.fanavacard.mobile.core.money.domain.model.valueObject

import com.fanavacard.mobile.core.money.domain.exception.MoneyException
import com.fanavacard.mobile.core.money.domain.model.valueObject.Money.Companion.of
import com.fanavacard.mobile.core.money.domain.model.valueObject.Money.Companion.ofExact
import com.fanavacard.mobile.core.money.domain.policy.RoundingPolicy
import java.math.BigDecimal
import java.math.RoundingMode as JavaRounding

/**
 * Money is a Value Object: immutable, compared by value, no identity.
 *
 * [of] rounds to a currency-correct scale by default (using [com.fanavacard.mobile.core.money.domain.policy.RoundingPolicy],
 * default [com.fanavacard.mobile.core.money.domain.policy.RoundingPolicy.CurrencyDefault]) — so a Money built the normal way,
 * including one about to be persisted, is always in a valid, storable state.
 *
 * [ofExact] skips rounding, for intermediate calculations where full precision
 * must be preserved across a chain of operations (e.g. multiply then divide).
 * Call [rounded] before persisting or comparing an exact Money against a
 * rounded one.
 */
class Money private constructor(
    val amount: BigDecimal,
    val currency: Currency
) : Comparable<Money> {

    init {
        if (amount < BigDecimal.ZERO) {
            throw MoneyException.NegativeNotAllowed()
        }
    }

    companion object {

        fun of(
            amount: BigDecimal,
            currency: Currency,
            policy: RoundingPolicy = RoundingPolicy.CurrencyDefault
        ): Money = Money(policy.apply(amount, currency), currency)

        fun of(
            value: String,
            currency: Currency,
            policy: RoundingPolicy = RoundingPolicy.CurrencyDefault
        ): Money = of(BigDecimal(value), currency, policy)

        /** Constructs Money without rounding. See class-level doc. */
        fun ofExact(amount: BigDecimal, currency: Currency): Money =
            Money(amount, currency)

        fun zero(currency: Currency): Money =
            Money(BigDecimal.ZERO, currency)
    }

    fun rounded(policy: RoundingPolicy = RoundingPolicy.CurrencyDefault): Money =
        Money(policy.apply(amount, currency), currency)

    /** The smallest representable unit for this currency (e.g. 0.01 USD, 1 JPY). */
    private fun smallestUnit(): Money =
        Money(BigDecimal.ONE.movePointLeft(currency.fractionDigits), currency)

    private fun assertSame(other: Money) {
        if (currency != other.currency)
            throw MoneyException.DifferentCurrency()
    }

    operator fun plus(other: Money): Money {
        assertSame(other)
        return Money(amount + other.amount, currency)
    }

    operator fun minus(other: Money): Money {
        assertSame(other)
        return Money(amount - other.amount, currency)
    }

    /** Multiplies by an arbitrary-precision factor. Result is not auto-rounded. */
    fun multiply(factor: BigDecimal): Money =
        Money(amount * factor, currency)

    fun multiply(factor: String): Money =
        multiply(BigDecimal(factor))

    operator fun times(multiplier: Int): Money =
        multiply(BigDecimal(multiplier))

    fun divide(divisor: Int, policy: RoundingPolicy = RoundingPolicy.CurrencyDefault): Money {
        if (divisor == 0) throw MoneyException.DivisionByZero()
        if (divisor < 0) throw MoneyException.InvalidDivisor(divisor)

        // Divide at generous intermediate precision first (raw BigDecimal.divide
        // throws on non-terminating decimals), then apply the final policy.
        val intermediate = amount.divide(
            BigDecimal(divisor),
            amount.scale() + currency.fractionDigits + 10,
            JavaRounding.HALF_UP
        )
        return Money(policy.apply(intermediate, currency), currency)
    }

    override fun compareTo(other: Money): Int {
        assertSame(other)
        return amount.compareTo(other.amount)
    }

    fun validateScale(): Money {
        require(amount.scale() <= currency.fractionDigits) {
            "Amount has more than ${currency.fractionDigits} fractional digits for $currency."
        }
        return this
    }

    fun isZero(): Boolean = amount.signum() == 0

    /**
     * Splits this amount into [parts] pieces whose sum equals the original
     * amount exactly, distributing the remainder one smallest-unit at a time
     * across the first parts. Safe for zero-decimal currencies (e.g. JPY).
     */
    fun allocate(parts: Int): List<Money> {
        if (parts <= 0) throw MoneyException.InvalidAllocationParts(parts)

        val low = this.divide(parts)
        val remainder = this - (low * parts)
        val remainderUnits = remainder.amount
            .movePointRight(currency.fractionDigits)
            .toInt()

        return List(parts) { index ->
            if (index < remainderUnits) low + smallestUnit() else low
        }
    }

    override fun equals(other: Any?): Boolean =
        other is Money && amount.compareTo(other.amount) == 0 && currency == other.currency

    override fun hashCode(): Int =
        amount.stripTrailingZeros().hashCode() * 31 + currency.hashCode()

    override fun toString(): String = "$amount $currency"
}
