package com.fanavacard.mobile.features.service.presentation.contract

import com.fanavacard.mobile.features.card.domain.model.entity.CardId

sealed interface ServiceEvent {

    data object OnBack : ServiceEvent

    data class MoreClicked(val id: CardId) : ServiceEvent

    data object NavigateKahroba : ServiceEvent
}
