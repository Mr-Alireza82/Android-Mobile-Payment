package com.fanavacard.mobile.features.service.presentation.component

import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import kotlinx.collections.immutable.ImmutableList

@Composable
fun ServiceUiPager(
    modifier: Modifier = Modifier,
    cardWidth: Dp,
    edgePadding: Dp,
    pageSpacing: Dp,
    pages: ImmutableList<ServiceModel>,
    onCardClick: (CardId) -> Unit,
    onMoreClick: () -> Unit
) {

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { pages.size }
    )

    HorizontalPager(
        state = pagerState,
        modifier = modifier,
        pageSpacing = pageSpacing,
        pageSize = PageSize.Fixed(cardWidth),
        contentPadding = PaddingValues(horizontal = edgePadding),
        beyondViewportPageCount = 1,
        snapPosition = SnapPosition.Center,
    ) { page ->

        ServiceUiPage(
            item = pages[page],
            onCardClick = onCardClick
        )
    }
}
