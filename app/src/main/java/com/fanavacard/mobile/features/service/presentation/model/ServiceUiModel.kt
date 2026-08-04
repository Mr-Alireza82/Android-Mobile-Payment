package com.fanavacard.mobile.features.service.presentation.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fanavacard.mobile.core.ui.bank.model.BankColorScheme
import com.fanavacard.mobile.features.card.domain.model.entity.CardId

data class ServiceUiModel(
    val id: CardId,
    val label: String,
    val icon: @Composable (Modifier) -> Unit,
    val colors: BankColorScheme
)
