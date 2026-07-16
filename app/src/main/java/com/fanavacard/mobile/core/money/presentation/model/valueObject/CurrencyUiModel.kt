package com.fanavacard.mobile.core.money.presentation.model.valueObject

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * UI-layer representation of a currency for display purposes.
 * Deliberately separate from the domain Currency enum — this carries
 * presentation concerns (icon, display name) that the domain model
 * should never know about.
 */
data class CurrencyUiModel(
    val code: String,
    val displayName: String,
    val icon: ImageVector?
)
