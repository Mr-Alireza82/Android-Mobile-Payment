package com.fanavacard.mobile.features.home.presentation.contract

import com.fanavacard.mobile.features.card.domain.model.entity.CardId

sealed interface HomeEvent {

    data object Back : HomeEvent

    data object ShowMoreMenu : HomeEvent

    data object NavigateToKahroba : HomeEvent

    data object NavigateToAddCard : HomeEvent

    data class ShowCardMenu(val id: CardId) : HomeEvent

    data class ShareCard(val id: CardId) : HomeEvent

    data class ShowMessage(val message: String) : HomeEvent
}
