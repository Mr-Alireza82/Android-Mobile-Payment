package com.fanavacard.mobile.features.home.presentation.viewmodel

import com.fanavacard.mobile.core.mvi.Reducer
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.mapper.dto.toCardUiModel
import com.fanavacard.mobile.features.card.presentation.model.aggregate.AddCardPage
import com.fanavacard.mobile.features.card.presentation.model.aggregate.CardPage
import com.fanavacard.mobile.features.card.presentation.model.aggregate.CardPagerItem
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.home.presentation.contract.HomeContent
import com.fanavacard.mobile.features.home.presentation.contract.HomeState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList

object HomeReducer : Reducer<HomeState, HomePartialChange> {

    override fun reduce(state: HomeState, change: HomePartialChange): HomeState = when (change) {

        HomePartialChange.Loading ->
            state.copy(content = HomeContent.Loading)

        is HomePartialChange.LoadFailed ->
            state.copy(content = HomeContent.Error(change.message))

        is HomePartialChange.CardsLoaded ->
            state.copy(
                content = buildContent(
                    cards = change.cards,
                    balances = change.balances,
                    selectedIndex = state.selectedIndex // preserve position across a silent refresh
                )
            )

        is HomePartialChange.PageSelected ->
            state.withData { it.copy(selectedIndex = change.index) }

        is HomePartialChange.BalanceChanged ->
            state.withData { data ->
                data.copy(pages = data.pages.replacingBalance(change.id, change.balance))
            }
    }

    private fun buildContent(
        cards: List<CardData>,
        balances: Map<CardId, BalanceUiState>,
        selectedIndex: Int
    ): HomeContent {

        if (cards.isEmpty()) return HomeContent.Empty

        val pages = cards
            .map { card -> CardPage(card.toCardUiModel(balance = balances[card.id] ?: BalanceUiState.Hidden)) }
            .plus(AddCardPage)
            .toPersistentList()

        return HomeContent.Data(
            pages = pages,
            selectedIndex = selectedIndex.coerceIn(0, pages.lastIndex)
        )
    }

    private inline fun HomeState.withData(transform: (HomeContent.Data) -> HomeContent.Data): HomeState {
        val data = content as? HomeContent.Data ?: return this
        return copy(content = transform(data))
    }

    private fun ImmutableList<CardPagerItem>.replacingBalance(
        id: CardId,
        balance: BalanceUiState
    ): ImmutableList<CardPagerItem> = map { item ->
        if (item is CardPage && item.card.id == id) CardPage(item.card.copy(balance = balance)) else item
    }.toPersistentList()
}
