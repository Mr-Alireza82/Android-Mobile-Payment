package com.fanavacard.mobile.features.card.domain.model.valueObject

data class CardExpireDate(
    val year: Int,
    val month: Int
) {

    init {
        require(year.toString().length == 4) { "سال انقضا باید 4 رقم باشد" }
        require(month in 1..12) { "ماه انقضا باید بین ۱ تا ۱۲ باشد" }
    }
}
