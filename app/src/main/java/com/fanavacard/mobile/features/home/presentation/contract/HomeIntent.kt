package com.fanavacard.mobile.features.home.presentation.contract

import com.fanavacard.mobile.features.card.domain.model.entity.CardId

sealed interface HomeIntent {

    data class PageChanged(val index: Int) : HomeIntent

    data class ShareCard(val id: CardId) : HomeIntent

    data class MoreClicked(val id: CardId) : HomeIntent

    data class ToggleBalance(val id: CardId) : HomeIntent

    data object AddCardClicked : HomeIntent

    data object Retry : HomeIntent
}
