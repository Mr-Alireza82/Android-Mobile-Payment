package com.fanavacard.mobile.features.service.presentation.model

import android.graphics.drawable.Icon
import androidx.compose.ui.unit.Dp
import com.fanavacard.mobile.core.ui.bank.model.BankColorScheme
import com.fanavacard.mobile.features.card.domain.model.entity.CardId

data class ServiceUiModel(
    val id: CardId,
    val label: String,
    val icon: Icon,
    val colors: BankColorScheme,
    val resolution: Dp,
    val spacing: Dp
)
