package com.fanavacard.mobile.features.card.presentation.card.model.aggregate

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState

/**
 * Immutable model consumed by the Card UI components.
 *
 * It contains only information required to render a card.
 */
@Immutable
data class CardUiModel(

    val id: CardId,

    val bank: Bank,

    val maskedNumber: String,

    val balance: BalanceUiState,

    val isFavorite: Boolean

)
