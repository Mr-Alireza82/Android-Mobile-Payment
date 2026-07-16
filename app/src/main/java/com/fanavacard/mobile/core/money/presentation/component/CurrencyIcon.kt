package com.fanavacard.mobile.core.money.presentation.component

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel

/**
 * Renders a currency's icon, falling back to a generic glyph when the
 * specific currency has no icon mapped yet.
 *
 * This is the single place that decides what "no icon" looks like — keeps
 * CurrencyUiModel.icon truthfully nullable (the mapper doesn't invent data)
 * while every screen gets consistent fallback behavior for free.
 */
@Composable
fun CurrencyIcon(
    currency: CurrencyUiModel,
    modifier: Modifier = Modifier
) {
    Icon(
        imageVector = currency.icon ?: Icons.Filled.AttachMoney,
        contentDescription = currency.displayName,
        modifier = modifier.size(16.dp)
    )
}
