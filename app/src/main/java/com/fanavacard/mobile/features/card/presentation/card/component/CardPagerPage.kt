package com.fanavacard.mobile.features.card.presentation.card.component

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fanavacard.mobile.core.bank.presentation.mapper.presentation
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.AddCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.BankCardItem
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem

@Composable
fun CardPagerPage(
    aspectRatio: Float,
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
                aspectRatio =  aspectRatio,
                item = item,
                onCardClick = onCardClick,
                onShareClick = onShareClick,
                onMoreClick = onMoreClick,
                onShowBalance = onShowBalance
            )

        AddCardItem ->
            AddCardPageContent(
                aspectRatio =  aspectRatio,
                onAddCard = onAddCard
            )
    }
}

@Composable
private fun BankCardPageContent(
    aspectRatio: Float,
    item: BankCardItem,
    onCardClick: (CardId) -> Unit,
    onShareClick: (CardId) -> Unit,
    onMoreClick: (CardId) -> Unit,
    onShowBalance: (CardId) -> Unit,
) {

    val presentation = item.card.bank.presentation()

    CardItemContainer(
        modifier = Modifier.aspectRatio(aspectRatio),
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
    aspectRatio: Float,
    onAddCard: () -> Unit
) {

    CardItemContainer(
        modifier = Modifier.aspectRatio(aspectRatio),
        onClick = onAddCard
    ) {
        AddCardUiItem()
    }
}
