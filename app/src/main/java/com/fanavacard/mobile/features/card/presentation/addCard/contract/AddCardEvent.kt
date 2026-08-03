package com.fanavacard.mobile.features.card.presentation.addCard.contract

sealed interface AddCardEvent {

    data object OnBack : AddCardEvent
}
