package com.fanavacard.mobile.core.ui.card.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.model.aggregate.AddCardPage
import com.fanavacard.mobile.features.card.presentation.model.aggregate.CardPage
import com.fanavacard.mobile.features.card.presentation.model.aggregate.CardPagerItem
import kotlinx.collections.immutable.ImmutableList
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun CardPager(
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
    LaunchedEffect(selectedPage) {
        if (pagerState.currentPage != selectedPage) {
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
        pageSpacing = 18.dp,
        contentPadding = PaddingValues(horizontal = 24.dp),
        beyondViewportPageCount = 1, // rename to beyondBoundsPageCount on older Compose Foundation
        key = { pages[it].key }
    ) { page ->

        when (val item = pages[page]) {

            is CardPage -> {
                BankCardUiItem(
                    modifier = Modifier.fillMaxWidth(),
                    card = item.card,
                    onClick = { onCardClick(item.card.id) },
                    onShareClick = onShareClick,
                    onMoreClick = onMoreClick,
                    onBalanceClick = onShowBalance
                )
            }

            AddCardPage -> {
                AddCardUiItem(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onAddCard
                )
            }
        }
    }
}
