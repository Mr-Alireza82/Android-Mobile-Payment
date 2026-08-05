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
import com.fanavacard.mobile.features.home.presentation.contract.ServiceContent
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.presentation.mapper.toServiceUiModel
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList

object HomeReducer : Reducer<HomeState, HomePartialChange> {

    override fun reduce(
        state: HomeState,
        change: HomePartialChange
    ): HomeState =
        when (change) {
            is HomePartialChange.Card -> state.reduceCard(change.change)
            is HomePartialChange.Service -> state.reduceService(change.change)
        }

    private fun HomeState.reduceCard(change: CardPartialChange): HomeState =
        when (change) {

            CardPartialChange.Loading ->
                withCardContent(CardContent.Loading)

            is CardPartialChange.LoadFailed ->
                withCardContent(CardContent.Error(change.message))

            is CardPartialChange.CardsLoaded -> {

                val pages = buildCardPages(
                    cards = change.cards,
                    balances = change.balances
                )

                val previousIndex = (card.content as? CardContent.Data)?.selectedIndex ?: 0
                val maxIndex = (pages.size - 1).coerceAtLeast(0)

                withCardContent(
                    CardContent.Data(
                        pages = pages,
                        selectedIndex = previousIndex.coerceIn(0, maxIndex)
                    )
                )
            }

            is CardPartialChange.PageSelected ->
                updateCardData { data ->
                    data.copy(selectedIndex = change.index)
                }

            is CardPartialChange.BalanceChanged ->
                updateCardData { data ->
                    data.copy(
                        pages = data.pages.replacingBalance(
                            id = change.id,
                            balance = change.balance
                        )
                    )
                }
        }

    private fun HomeState.reduceService(change: ServicePartialChange): HomeState =
        when (change) {

            ServicePartialChange.Loading ->
                withServiceContent(ServiceContent.Loading)

            is ServicePartialChange.LoadFailed ->
                withServiceContent(ServiceContent.Error(change.message))

            is ServicePartialChange.ServicesLoaded ->
                withServiceContent(
                    ServiceContent.Data(
                        pages = buildServicePages(change.services)
                    )
                )
        }

    private fun buildCardPages(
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

    private fun buildServicePages(services: List<ServiceModel>): ImmutableList<ServiceUiModel> =
        services.map { it.toServiceUiModel() }.toPersistentList()

    private fun HomeState.withCardContent(content: CardContent): HomeState =
        copy(card = card.copy(content = content))

    private fun HomeState.withServiceContent(content: ServiceContent): HomeState =
        copy(service = service.copy(content = content))

    private inline fun HomeState.updateCardData(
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
