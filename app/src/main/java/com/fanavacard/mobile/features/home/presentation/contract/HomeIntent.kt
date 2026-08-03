package com.fanavacard.mobile.features.home.presentation.contract

import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.presentation.contract.ServiceIntent

sealed interface HomeIntent {

    data class Card(val card: CardIntent) : HomeIntent

    data class Service(val service: ServiceIntent) : HomeIntent
}

sealed interface CardIntent {

    data class PageChanged(val index: Int) : CardIntent

    data class ShareCard(val id: CardId) : CardIntent

    data class MoreClicked(val id: CardId) : CardIntent

    data class ToggleBalance(val id: CardId) : CardIntent

    data object AddCardClicked : CardIntent

    data object Retry : CardIntent

}
