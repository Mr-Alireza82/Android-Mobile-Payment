package com.fanavacard.mobile.features.card.presentation.addCard.contract

sealed interface AddCardIntent {

    data class CardNumberChanged(val number: String) : AddCardIntent

    data class ExpireMonthChange(val month: String) : AddCardIntent

    data class ExpireYearChange(val year: String) : AddCardIntent

    data class TitleChange(val title: String) : AddCardIntent

    data class DefaultCardChange(val default: Boolean) : AddCardIntent

    data object AddCardClicked : AddCardIntent
}
