package com.fanavacard.mobile.core.ui.component

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun ActionButton(
    modifier: Modifier = Modifier,
    image: ImageVector,
    content: String?,
    tint: Color,
    onClick: (() -> Unit)?
) {
    IconButton(
        modifier = modifier,
        enabled = onClick != null,
        onClick = {
            onClick?.invoke()
        }
    ) {
        Icon(
            imageVector = image,
            contentDescription = content,
            tint = tint
        )
    }
}
