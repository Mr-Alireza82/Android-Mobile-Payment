package com.fanavacard.mobile.features.service.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.core.ui.bank.model.BankColorScheme
import com.fanavacard.mobile.core.ui.theme.colors
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.component.CardItemContainer
import com.fanavacard.mobile.features.service.presentation.mapper.icon
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel

@Composable
fun ServiceUiPage(
    aspectRatio: Float,
    item: ServiceUiModel,
    onCardClick: (CardId) -> Unit
) {

    val colors = item.label.colors(isSystemInDarkTheme())

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CardItemContainer(
            modifier = Modifier.aspectRatio(aspectRatio),
            onClick = { onCardClick(item.id) },
            colors = CardDefaults.cardColors(
                containerColor = colors.secondary
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            border = BorderStroke(
                width = 0.dp,
                color = MaterialTheme.colorScheme.outline
            ),
        ) {
            ServiceCardItem(
                item = item,
                colors = colors
            )
        }

        Spacer(modifier = Modifier.padding(6.dp))

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = item.label.name,
            color = colors.content,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ServiceCardItem(
    modifier: Modifier = Modifier,
    item: ServiceUiModel,
    colors: BankColorScheme
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        item.label.icon()(Modifier.size(52.dp))
    }
}
