package com.fanavacard.mobile.features.home.presentation.viewmodel

import com.fanavacard.mobile.core.mvi.Reducer
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.dto.toCardUiModel
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.AddCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.BankCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.home.presentation.contract.CardContent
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
                state.withCardContent(CardContent.Loading)

            is HomePartialChange.LoadFailed ->
                state.withCardContent(CardContent.Error(change.message))

            is HomePartialChange.CardsLoaded -> {

                val pages = buildPages(
                    cards = change.cards,
                    balances = change.balances
                )

                val previousIndex = (state.card.content as? CardContent.Data)?.selectedIndex ?: 0
                val maxIndex = (pages.size - 1).coerceAtLeast(0)

                state.withCardContent(
                    CardContent.Data(
                        pages = pages,
                        selectedIndex = previousIndex.coerceIn(0, maxIndex)
                    )
                )
            }

            is HomePartialChange.PageSelected ->
                state.updateData { data ->
                    data.copy(selectedIndex = change.index)
                }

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

    private fun buildPages(
        cards: List<CardData>,
        balances: Map<CardId, BalanceUiState>
    ): ImmutableList<CardPagerItem> =
        buildList<CardPagerItem> {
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

    private fun HomeState.withCardContent(content: CardContent): HomeState =
        copy(card = card.copy(content = content))

    private inline fun HomeState.updateData(
        transform: (CardContent.Data) -> CardContent.Data
    ): HomeState {

        val data = card.content as? CardContent.Data ?: return this

        return withCardContent(transform(data))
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
