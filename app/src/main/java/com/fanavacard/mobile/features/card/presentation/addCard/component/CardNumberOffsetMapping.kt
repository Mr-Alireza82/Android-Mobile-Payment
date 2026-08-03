package com.fanavacard.mobile.features.card.presentation.addCard.component

import androidx.compose.ui.text.input.OffsetMapping

class CardNumberOffsetMapping : OffsetMapping {

    override fun originalToTransformed(offset: Int): Int {
        val spacesBefore = (offset.coerceIn(0, 16) / 4).coerceAtMost(3)
        return offset + spacesBefore
    }

    override fun transformedToOriginal(offset: Int): Int {
        val spacesBefore = (offset.coerceIn(0, 19) / 5).coerceAtMost(3)
        return (offset - spacesBefore).coerceIn(0, 16)
    }
}
