package com.fanavacard.mobile.features.card.presentation.addCard.contract

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration

sealed interface AddCardIntent {

    data class CardNumberChanged(val number: String) : AddCardIntent

    data class ExpireMonthChange(val month: String) : AddCardIntent

    data class ExpireYearChange(val year: String) : AddCardIntent

    data class TitleChange(val title: String) : AddCardIntent

    data class DefaultCardChange(val default: Boolean) : AddCardIntent

    data class AddCardClicked(val card: CardRegistration) : AddCardIntent
}
