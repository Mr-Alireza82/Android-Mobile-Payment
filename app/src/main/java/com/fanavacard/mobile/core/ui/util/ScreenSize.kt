package com.fanavacard.mobile.core.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp

@Immutable
data class ScreenSize(
    val widthDp: Dp,
    val heightDp: Dp,
    val widthPx: Int,
    val heightPx: Int
) {

    val sizeDp get() = androidx.compose.ui.unit.DpSize(widthDp, heightDp)

    val sizePx get() = IntSize(widthPx, heightPx)
}

@Composable
fun rememberScreenSize(): ScreenSize {

    val configuration = LocalConfiguration.current
    val density = LocalDensity.current

    return with(density) {
        ScreenSize(
            widthDp = configuration.screenWidthDp.dp,
            heightDp = configuration.screenHeightDp.dp,
            widthPx = configuration.screenWidthDp.dp.roundToPx(),
            heightPx = configuration.screenHeightDp.dp.roundToPx()
        )
    }
}
