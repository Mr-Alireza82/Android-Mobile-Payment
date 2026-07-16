package com.fanavacard.mobile.features.home.presentation.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.presentation.model.aggregate.CardPagerItem
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class HomeState(
    val content: HomeContent = HomeContent.Loading
) {
    val selectedIndex: Int
        get() = (content as? HomeContent.Data)?.selectedIndex ?: 0
}

sealed interface HomeContent {

    data object Loading : HomeContent

    data object Empty : HomeContent

    data class Error(val message: String) : HomeContent

    data class Data(
        val pages: ImmutableList<CardPagerItem>,
        val selectedIndex: Int = 0
    ) : HomeContent
}
