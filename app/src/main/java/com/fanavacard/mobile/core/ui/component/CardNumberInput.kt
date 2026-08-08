package com.fanavacard.mobile.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun CardNumberInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false
) {
    var isFocused by remember {
        mutableStateOf(false)
    }

    val shape = RoundedCornerShape(16.dp)

    val borderColor = when {
        isError -> MaterialTheme.colorScheme.error
        isFocused -> MaterialTheme.colorScheme.primary
        else -> Color.Transparent
    }

    BasicTextField(
        value = value,
        onValueChange = { input ->
            val digits = input.filter(Char::isDigit)

            if (digits.length <= 16) {
                onValueChange(digits)
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .onFocusChanged {
                isFocused = it.isFocused
            }
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                shape = shape
            )
            .border(
                width = if (isFocused || isError) 1.5.dp else 0.dp,
                color = borderColor,
                shape = shape
            )
            .padding(horizontal = 16.dp),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        ),
        singleLine = true,
        textStyle = TextStyle(
            color = Color.Transparent
        ),
        cursorBrush = SolidColor(
            MaterialTheme.colorScheme.onSurface
        ),
        decorationBox = { innerTextField ->

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterStart
            ) {

                CardNumberGroups(
                    value = value
                )

                /*
                 * Real input.
                 *
                 * It remains responsible for keyboard,
                 * cursor, selection and IME.
                 */
                Box(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    innerTextField()
                }
            }
        }
    )
}

@Composable
private fun CardNumberGroups(
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        CardNumberGroup(
            value = value.take(4),
            modifier = Modifier.weight(1f)
        )

        CardNumberGroup(
            value = value.drop(4).take(4),
            modifier = Modifier.weight(1f)
        )

        CardNumberGroup(
            value = value.drop(8).take(4),
            modifier = Modifier.weight(1f)
        )

        CardNumberGroup(
            value = value.drop(12).take(4),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun CardNumberGroup(
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(4) { index ->

            val character = value.getOrNull(index)

            androidx.compose.material3.Text(
                text = character?.toString() ?: "—",
                style = MaterialTheme.typography.bodyLarge,
                color = if (character == null) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )
        }
    }
}
