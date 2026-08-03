package com.fanavacard.mobile.features.card.presentation.card.component

import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem
import kotlinx.collections.immutable.ImmutableList
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun CardPager(
    cardWidth: Dp,
    edgePadding: Dp,
    pages: ImmutableList<CardPagerItem>,
    selectedPage: Int,
    modifier: Modifier = Modifier,
    onPageChanged: (Int) -> Unit,
    onCardClick: (CardId) -> Unit,
    onShareClick: (CardId) -> Unit,
    onMoreClick: (CardId) -> Unit,
    onShowBalance: (CardId) -> Unit,
    onAddCard: () -> Unit
) {

    val pagerState = rememberPagerState(
        initialPage = selectedPage,
        pageCount = { pages.size }
    )

    // VM -> Pager
    LaunchedEffect(selectedPage, pages.size) {
        if (selectedPage in pages.indices && pagerState.currentPage != selectedPage) {
            pagerState.animateScrollToPage(selectedPage)
        }
    }

    // Pager -> VM
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }
            .distinctUntilChanged()
            .collect(onPageChanged)
    }

    HorizontalPager(
        state = pagerState,
        modifier = modifier,
        pageSpacing = 10.dp,
        pageSize = PageSize.Fixed(cardWidth),
        contentPadding = PaddingValues(horizontal = edgePadding),
        beyondViewportPageCount = 1,
        snapPosition = SnapPosition.Center,
        key = { pages[it].key }
    ) { page ->
        CardPagerPage(
            item = pages[page],
            onCardClick = onCardClick,
            onShareClick = onShareClick,
            onMoreClick = onMoreClick,
            onShowBalance = onShowBalance,
            onAddCard = onAddCard
        )
    }
}
