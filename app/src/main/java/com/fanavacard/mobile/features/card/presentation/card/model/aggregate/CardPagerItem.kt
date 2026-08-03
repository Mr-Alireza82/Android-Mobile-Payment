package com.fanavacard.mobile.features.card.presentation.card.model.aggregate

sealed interface CardPagerItem {
    val key: String
}

data class BankCardItem(
    val card: CardUiModel
) : CardPagerItem {
    override val key get() = "card:${card.id.value}"
}

data object AddCardItem : CardPagerItem {
    override val key get() = "add_card"
}
