package com.fanavacard.mobile.features.card.presentation.card.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun CardItemContainer(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    colors: CardColors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ),
    elevation: CardElevation = CardDefaults.cardElevation(
        defaultElevation = 1.dp
    ),
    border: BorderStroke? = BorderStroke(
        1.dp,
        MaterialTheme.colorScheme.outline
    ),
    content: @Composable () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.aspectRatio(0.75f),
        shape = CardDefaults.elevatedShape,
        colors = colors,
        border = border,
        elevation = elevation
    ) {
        content()
    }
}
