package com.fanavacard.mobile.features.home.presentation.viewmodel

import com.fanavacard.mobile.core.mvi.Reducer
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.dto.toCardUiModel
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.AddCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.BankCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.home.presentation.contract.HomeContent
import com.fanavacard.mobile.features.home.presentation.contract.HomeState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList

object HomeReducer : Reducer<HomeState, HomePartialChange> {

    override fun reduce(
        state: HomeState,
        change: HomePartialChange
    ): HomeState =
        when (change) {

            HomePartialChange.Loading ->
                state.copy(content = HomeContent.Loading)

            is HomePartialChange.LoadFailed ->
                state.copy(content = HomeContent.Error(change.message))

            is HomePartialChange.CardsLoaded -> {

                val content = buildContent(
                    cards = change.cards,
                    balances = change.balances
                )

                val maxIndex = (content.pages.size - 1).coerceAtLeast(0)

                state.copy(
                    content = content,
                    selectedIndex = state.selectedIndex.coerceIn(0, maxIndex)
                )
            }

            is HomePartialChange.PageSelected ->
                state.copy(selectedIndex = change.index)

            is HomePartialChange.BalanceChanged ->
                state.updateData { data ->
                    data.copy(
                        pages = data.pages.replacingBalance(
                            id = change.id,
                            balance = change.balance
                        )
                    )
                }
        }

    private fun buildContent(
        cards: List<CardData>,
        balances: Map<CardId, BalanceUiState>
    ): HomeContent.Data {

        val pages: ImmutableList<CardPagerItem> = buildList<CardPagerItem> {
            add(AddCardItem)
            addAll(
                cards.map { card ->
                    BankCardItem(
                        card.toCardUiModel(
                            balance = balances[card.id] ?: BalanceUiState.Hidden
                        )
                    )
                }
            )
        }.toPersistentList()

        return HomeContent.Data(
            pages = pages
        )
    }

    private inline fun HomeState.updateData(
        transform: (HomeContent.Data) -> HomeContent.Data
    ): HomeState {

        val data = content as? HomeContent.Data ?: return this

        return copy(
            content = transform(data)
        )
    }

    private fun ImmutableList<CardPagerItem>.replacingBalance(
        id: CardId,
        balance: BalanceUiState
    ): ImmutableList<CardPagerItem> =
        map { item ->
            when {
                item is BankCardItem && item.card.id == id ->
                    item.copy(
                        card = item.card.copy(
                            balance = balance
                        )
                    )

                else -> item
            }
        }.toPersistentList()
}
