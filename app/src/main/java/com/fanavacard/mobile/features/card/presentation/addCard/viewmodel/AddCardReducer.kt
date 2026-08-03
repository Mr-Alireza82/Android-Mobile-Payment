package com.fanavacard.mobile.features.card.presentation.addCard.viewmodel

import com.fanavacard.mobile.core.mvi.Reducer
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardState

object AddCardReducer : Reducer<AddCardState, AddCardPartialChange> {

    override fun reduce(
        state: AddCardState,
        change: AddCardPartialChange
    ): AddCardState =
        when (change) {

            is AddCardPartialChange.NewCardNumber ->
                state.copy(cardNumber = change.number)

            is AddCardPartialChange.BankDetected ->
                state.copy(bank = change.bank)
        }
}
