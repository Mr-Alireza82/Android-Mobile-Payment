package com.fanavacard.mobile.features.service.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel
import kotlinx.collections.immutable.ImmutableList

@Composable
fun ServiceUiPager(
    modifier: Modifier = Modifier,
    cardWidth: Dp,
    edgePadding: Dp,
    pageSpacing: Dp,
    aspectRatio: Float,
    pages: ImmutableList<ServiceUiModel>,
    onCardClick: (CardId) -> Unit,
    onMoreClick: () -> Unit
) {

    if (pages.isEmpty()) return

    // Height is wrap-content on purpose: this Column sizes itself to header + spacer +
    // LazyRow's tallest visible item, instead of the row forcing a fixed height that can
    // clip whatever's below the card (see ServiceUiPage).
    Column(modifier = modifier) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Services",
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.weight(1f))

            Text(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onMoreClick)
                    .padding(10.dp),
                text = "More >",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal
            )
        }

        Spacer(Modifier.height(10.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(pageSpacing),
            contentPadding = PaddingValues(horizontal = edgePadding)
        ) {
            items(
                count = pages.size,
                key = { pages[it].id.value }
            ) { page ->
                ServiceUiPage(
                    modifier = Modifier.width(cardWidth),
                    aspectRatio = aspectRatio,
                    item = pages[page],
                    onCardClick = onCardClick
                )
            }
        }
    }
}
