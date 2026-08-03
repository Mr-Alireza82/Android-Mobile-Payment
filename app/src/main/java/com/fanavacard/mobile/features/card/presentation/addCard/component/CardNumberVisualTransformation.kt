package com.fanavacard.mobile.features.card.presentation.addCard.component

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class CardNumberVisualTransformation : VisualTransformation {

    override fun filter(text: AnnotatedString): TransformedText {

        val out = buildString {

            text.text.forEachIndexed { index, c ->

                append(c)

                if ((index + 1) % 4 == 0 && index != text.lastIndex)
                    append(' ')
            }
        }

        return TransformedText(
            AnnotatedString(out),
            CardNumberOffsetMapping()
        )
    }
}
