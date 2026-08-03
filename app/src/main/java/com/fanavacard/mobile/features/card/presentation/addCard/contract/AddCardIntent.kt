package com.fanavacard.mobile.features.card.presentation.addCard.contract

sealed interface AddCardIntent {

    data class CardNumberChanged(val number: String) : AddCardIntent
}
