package com.fanavacard.mobile.features.service.presentation.component

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.core.ui.theme.colors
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

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { pages.size }
    )

    Column(
        modifier = modifier
    ) {

        Row(modifier = Modifier.padding(horizontal = 20.dp)) {

            Text(
                modifier = Modifier,
                text = "Services",
                color = pages[0].label.colors(isSystemInDarkTheme()).content,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Left
            )

            Spacer(Modifier.weight(1f))

            Text(
                modifier = Modifier,
                text = "More >",
                color = pages[0].label.colors(isSystemInDarkTheme()).content,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Right
            )
        }

        Spacer(Modifier.padding(10.dp))

        if (pages.isEmpty()) return

        LazyRow(
            modifier = modifier.size(cardWidth),
            horizontalArrangement = Arrangement.spacedBy(pageSpacing),
            contentPadding = PaddingValues(horizontal = edgePadding)
        ) {
            items(pages.size) { page ->
                ServiceUiPage(
                    aspectRatio = aspectRatio,
                    item = pages[page],
                    onCardClick = onCardClick
                )
            }
        }
    }
}
