package com.fanavacard.mobile.features.card.presentation.addCard.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.fanavacard.mobile.core.ui.bank.mapper.presentation
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.presentation.addCard.component.CardTemplate
import com.fanavacard.mobile.features.card.presentation.addCard.viewmodel.AddCardViewModel

@Composable
fun AddCardScreen(
    modifier: Modifier = Modifier,
    viewModel: AddCardViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onAddCard: (CardData) -> Unit  // Domain model, not ui model
) {

    val state by viewModel.state.collectAsState()

    CardTemplate(
        bankUi = state.bank.presentation(),
        cardNumber = state.cardNumber,
    )
}
