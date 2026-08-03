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
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel
import kotlinx.collections.immutable.ImmutableList

@Composable
fun ServiceUiPager(
    modifier: Modifier = Modifier,
    edgePadding: Dp,
    pages: ImmutableList<ServiceUiModel>,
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
        pageSpacing = pages[0].spacing,
        pageSize = PageSize.Fixed(pages[0].resolution),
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
