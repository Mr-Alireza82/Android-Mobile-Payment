package com.fanavacard.mobile.features.card.presentation.model.aggregate

import androidx.compose.runtime.Immutable

/**
 * `key` stays a Bundle-safe String on purpose — HorizontalPager saves the current
 * page's key across config changes/process death, and a non-Parcelable custom key
 * type crashes at runtime. Keeping both page kinds on the same String scheme avoids
 * falling back to `key: Any`.
 */
@Immutable
sealed interface CardPagerItem {
    val key: String
}

data class CardPage(val card: CardUiModel) : CardPagerItem {
    override val key: String = CARD_KEY_PREFIX + card.id.value // adjust `.value` if CardId's wrapped property is named differently
}

data object AddCardPage : CardPagerItem {
    override val key: String = ADD_CARD_KEY
}

private const val CARD_KEY_PREFIX = "card:"
private const val ADD_CARD_KEY = "add_card"
