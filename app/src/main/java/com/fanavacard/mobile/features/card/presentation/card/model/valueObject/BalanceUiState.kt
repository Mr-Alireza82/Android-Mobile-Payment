package com.fanavacard.mobile.features.card.presentation.card.model.valueObject

import androidx.compose.runtime.Immutable

@Immutable
sealed interface BalanceUiState {
    data object Hidden : BalanceUiState
    data object Loading : BalanceUiState
    data class Visible(val balance: MoneyUiModel) : BalanceUiState
    data class Error(val message: String) : BalanceUiState
}
