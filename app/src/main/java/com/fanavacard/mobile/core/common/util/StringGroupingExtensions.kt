package com.fanavacard.mobile.core.common.util

/**
 * Formats a numeric string by inserting a grouping separator every
 * [groupingSize] digits in the integer part.
 *
 * Examples:
 *  "12800250".groupDigits()            -> "12,800,250"
 *  "1234567.89".groupDigits()          -> "1,234,567.89"
 *  "-1234567".groupDigits('.')         -> "-1.234.567"
 */
fun String.groupDigits(
    groupingSeparator: Char = ',',
    groupingSize: Int = 3
): String {

    require(groupingSize > 0) {
        "groupingSize must be greater than zero."
    }

    if (isBlank()) return this

    val isNegative = startsWith('-')
    val unsigned = if (isNegative) drop(1) else this

    val parts = unsigned.split('.', limit = 2)

    val integerPart = parts[0]
    val fractionalPart = parts.getOrNull(1)

    val groupedInteger = integerPart
        .reversed()
        .chunked(groupingSize)
        .joinToString(groupingSeparator.toString())
        .reversed()

    return buildString {
        if (isNegative) append('-')
        append(groupedInteger)

        if (fractionalPart != null) {
            append('.')
            append(fractionalPart)
        }
    }
}
