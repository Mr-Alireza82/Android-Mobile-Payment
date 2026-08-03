package com.fanavacard.mobile.features.card.presentation.card.dto

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardUiModel
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState

fun CardData.toCardUiModel(
    balance: BalanceUiState = BalanceUiState.Hidden,
    isFavorite: Boolean = false // CardData doesn't carry this yet — wire in your favorites source when ready
): CardUiModel = CardUiModel(
    id = id,
    bank = bank,
    maskedNumber = cardNumber.masked(),
    balance = balance,
    isFavorite = isFavorite
)
