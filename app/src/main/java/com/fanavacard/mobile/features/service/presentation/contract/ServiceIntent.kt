package com.fanavacard.mobile.features.service.presentation.contract

import com.fanavacard.mobile.features.card.domain.model.entity.CardId

sealed interface ServiceIntent {

    data object OnBackClicked : ServiceIntent

    data class MoreClicked(val id: CardId) : ServiceIntent

    data class CardClicked(val id: CardId) : ServiceIntent

    data object Retry : ServiceIntent
}
