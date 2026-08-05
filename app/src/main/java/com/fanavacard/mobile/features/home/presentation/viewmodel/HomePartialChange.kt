package com.fanavacard.mobile.features.home.presentation.viewmodel

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel

/**
 * VM-only — never exposed to the UI.
 *
 * Composed per bounded context, same as HomeIntent/CardIntent/ServiceIntent: this way
 * "which context does this Loading/LoadFailed belong to" is never ambiguous at the
 * reduce() call site the way a single flat sealed interface would be.
 */
sealed interface HomePartialChange {

    data class Card(val change: CardPartialChange) : HomePartialChange

    data class Service(val change: ServicePartialChange) : HomePartialChange
}

sealed interface CardPartialChange {

    data object Loading : CardPartialChange

    data class LoadFailed(val message: String) : CardPartialChange

    data class CardsLoaded(
        val cards: List<CardData>,
        val balances: Map<CardId, BalanceUiState>
    ) : CardPartialChange

    data class PageSelected(val index: Int) : CardPartialChange

    data class BalanceChanged(val id: CardId, val balance: BalanceUiState) : CardPartialChange
}

sealed interface ServicePartialChange {

    data object Loading : ServicePartialChange

    data class LoadFailed(val message: String) : ServicePartialChange

    data class ServicesLoaded(val services: List<ServiceModel>) : ServicePartialChange
}
