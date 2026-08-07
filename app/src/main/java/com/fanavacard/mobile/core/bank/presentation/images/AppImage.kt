package com.fanavacard.mobile.core.bank.presentation.images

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