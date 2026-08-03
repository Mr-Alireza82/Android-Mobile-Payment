package com.fanavacard.mobile.features.card.presentation.card.component

import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fanavacard.mobile.core.ui.bank.mapper.presentation
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.AddCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.BankCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem

@Composable
fun CardPagerPage(
    item: CardPagerItem,
    onCardClick: (CardId) -> Unit,
    onShareClick: (CardId) -> Unit,
    onMoreClick: (CardId) -> Unit,
    onShowBalance: (CardId) -> Unit,
    onAddCard: () -> Unit
) {

    when (item) {
        is BankCardItem ->
            BankCardPageContent(
                item = item,
                onCardClick = onCardClick,
                onShareClick = onShareClick,
                onMoreClick = onMoreClick,
                onShowBalance = onShowBalance
            )

        AddCardItem ->
            AddCardPageContent(
                onAddCard = onAddCard
            )
    }
}

@Composable
private fun BankCardPageContent(
    item: BankCardItem,
    onCardClick: (CardId) -> Unit,
    onShareClick: (CardId) -> Unit,
    onMoreClick: (CardId) -> Unit,
    onShowBalance: (CardId) -> Unit,
) {

    val presentation = item.card.bank.presentation()

    CardItemContainer(
        modifier = Modifier,
        onClick = { onCardClick(item.card.id) },
        colors = CardDefaults.cardColors(
            containerColor = presentation.colors.secondary
        )
    ) {
        BankCardUiItem(
            card = item.card,
            onShareClick = onShareClick,
            onMoreClick = onMoreClick,
            onBalanceClick = onShowBalance
        )
    }
}

@Composable
private fun AddCardPageContent(
    onAddCard: () -> Unit
) {

    CardItemContainer(
        modifier = Modifier,
        onClick = onAddCard
    ) {
        AddCardUiItem()
    }
}
