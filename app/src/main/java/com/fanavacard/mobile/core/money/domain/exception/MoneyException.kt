package com.fanavacard.mobile.core.money.domain.exception

sealed class MoneyException(message: String) : RuntimeException(message) {
    class DifferentCurrency : MoneyException("Currencies must match")
    class NegativeNotAllowed : MoneyException("Amount cannot be negative")
    class DivisionByZero : MoneyException("Division by zero")
    class InvalidDivisor(divisor: Int) : MoneyException("Divisor must be positive, was $divisor")
    class InvalidAllocationParts(parts: Int) : MoneyException("Parts must be positive, was $parts")
}
