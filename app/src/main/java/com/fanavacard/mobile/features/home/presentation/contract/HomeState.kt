package com.fanavacard.mobile.features.home.presentation.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class HomeState(
    val card: HomeCardState,
    val service: HomeServiceState,
)

data class HomeCardState(
    val content: HomeContent = HomeContent.Loading,
    val selectedIndex: Int = 0
)

data class HomeServiceState()

sealed interface HomeContent {

    data object Loading : HomeContent

    data class Error(
        val message: String
    ) : HomeContent

    @Immutable
    data class Data(
        val pages: ImmutableList<CardPagerItem>
    ) : HomeContent
}
