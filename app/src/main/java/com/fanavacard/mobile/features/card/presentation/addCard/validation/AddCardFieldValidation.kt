package com.fanavacard.mobile.features.card.presentation.addCard.validation

/**
 * Three states, not two — "not valid yet" and "actually wrong" need different UI treatment.
 * Incomplete (e.g. month = "0", year = "2") is never shown as an error while the user is
 * still typing; Invalid always is. This is what lets "if first digit is 0, needs a second
 * digit" behave as a pending state instead of a premature red error.
 */
internal sealed interface FieldValidation {

    data object Valid : FieldValidation

    data object Incomplete : FieldValidation

    data class Invalid(val message: String) : FieldValidation
}

internal object AddCardFieldValidation {

    fun cardNumber(raw: String): FieldValidation = when {
        raw.isEmpty() -> FieldValidation.Invalid("شماره کارت را وارد کنید")
        raw.length < 16 -> FieldValidation.Incomplete
        else -> FieldValidation.Valid // sanitizeDigits(16) guarantees this is never > 16
    }

    fun expireMonth(raw: String): FieldValidation = when {
        raw.isEmpty() -> FieldValidation.Invalid("ماه انقضا را وارد کنید")
        raw == "0" -> FieldValidation.Incomplete // "0" alone is never a valid month
        raw.length == 1 -> FieldValidation.Valid // "1".."9" — already complete on its own
        else -> {
            val month = raw.toIntOrNull()
            if (month != null && month in 1..12) FieldValidation.Valid
            else FieldValidation.Invalid("ماه انقضا باید بین ۰۱ تا ۱۲ باشد")
        }
    }

    fun expireYear(raw: String): FieldValidation = when {
        raw.isEmpty() -> FieldValidation.Invalid("سال انقضا را وارد کنید")
        raw.length < 2 -> FieldValidation.Incomplete
        else -> FieldValidation.Valid // sanitizeDigits(2) guarantees this is exactly 2
    }
}

/** For live, per-keystroke updates — Incomplete never shows as an error mid-typing. */
internal fun FieldValidation.liveErrorMessage(): String? =
    (this as? FieldValidation.Invalid)?.message

/** For a submit attempt — Incomplete *does* need to surface something, or the tap silently does nothing. */
internal fun FieldValidation.submitErrorMessage(): String? = when (this) {
    is FieldValidation.Invalid -> message
    FieldValidation.Incomplete -> "این فیلد را کامل کنید"
    FieldValidation.Valid -> null
}

internal val FieldValidation.isReady: Boolean
    get() = this is FieldValidation.Valid

internal fun String.sanitizeDigits(maxLength: Int): String =
    filter(Char::isDigit).take(maxLength)
