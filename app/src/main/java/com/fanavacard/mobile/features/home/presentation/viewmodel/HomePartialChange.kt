package com.fanavacard.mobile.features.home.presentation.viewmodel

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState

/** VM-only — never exposed to the UI. */
sealed interface HomePartialChange {

    data object Loading : HomePartialChange

    data class LoadFailed(val message: String) : HomePartialChange

    data class CardsLoaded(
        val cards: List<CardData>,
        val balances: Map<CardId, BalanceUiState>
    ) : HomePartialChange

    data class PageSelected(val index: Int) : HomePartialChange

    data class BalanceChanged(val id: CardId, val balance: BalanceUiState) : HomePartialChange
}
