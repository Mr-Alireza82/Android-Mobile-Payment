package com.fanavacard.mobile.features.card.domain.model.valueObject

@JvmInline
value class CardNumber(
    val value: String
) {

    init {
        require(value.length == 16) { "شماره کارت باید ۱۶ رقم باشد" }
    }

    fun masked(): String = value.replaceRange(6, 12, "******")
}
