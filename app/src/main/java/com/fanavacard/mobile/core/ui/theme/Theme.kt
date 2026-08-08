package com.fanavacard.mobile.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    // Brand
    primary = DarkBlue,
    secondary = DarkRed,
    tertiary = Pink80,

    // Background
    background = DarkBackground,
    onBackground = White,

    // Base Surface
    surface = DarkBackground,
    onSurface = White,

    // Tonal Surfaces
    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkCard,
    surfaceContainer = DarkCardHigh,
    surfaceContainerHigh = DarkCardHighest,
    surfaceContainerHighest = DarkCardTop,

    // Variants
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,

    // Borders
    outline = DarkBorder,
    outlineVariant = DarkBorderVariant,

    // Misc
    onTertiary = Gray,
    tertiaryContainer = Purple40,
)

private val LightColorScheme = lightColorScheme(
    // Brand
    primary = LightBlue,
    secondary = LightRed,
    tertiary = Pink40,

    // Background
    background = LightBackground,
    onBackground = Black,

    // Base Surface
    surface = LightBackground,
    onSurface = Black,

    // Tonal Surfaces
    surfaceContainerLowest = White,
    surfaceContainerLow = LightCard,
    surfaceContainer = LightCardHigh,
    surfaceContainerHigh = LightCardHighest,
    surfaceContainerHighest = LightCardTop,

    // Variants
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,

    // Borders
    outline = LightBorder,
    outlineVariant = LightBorderVariant,

    // Misc
    onTertiary = Gray,
    tertiaryContainer = Purple80,
)

@Composable
fun MobileFanavacardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
