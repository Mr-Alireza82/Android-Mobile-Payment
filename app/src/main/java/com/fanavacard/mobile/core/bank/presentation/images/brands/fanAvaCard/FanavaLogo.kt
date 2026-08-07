package com.fanavacard.mobile.core.bank.presentation.images.brands.fanAvaCard

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.ImageVector

object FanavaLogo {

    @Composable
    fun imageVector(): ImageVector {

        val scheme = MaterialTheme.colorScheme

        return remember(scheme) {

            fanAvaCardSquare(
                primary = scheme.primary,
                secondary = scheme.secondary
            )

        }

    }

}
