package com.fanavacard.mobile.features.card.presentation.addCard.contract

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration

sealed interface AddCardEvent {

    data object OnBack : AddCardEvent

    data class CardAdded(val card: CardRegistration) : AddCardEvent

    data class ShowMessage(val message: String) : AddCardEvent
}
