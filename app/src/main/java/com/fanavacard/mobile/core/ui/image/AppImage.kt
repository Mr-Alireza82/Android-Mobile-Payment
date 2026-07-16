package com.fanavacard.mobile.core.ui.image

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector

sealed interface AppImage {

    data class Vector(
        val image: ImageVector
    ) : AppImage

    data class Drawable(
        @param:DrawableRes val resId: Int
    ) : AppImage
}
