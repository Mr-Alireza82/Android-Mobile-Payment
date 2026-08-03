package com.fanavacard.mobile.features.card.presentation.addCard.viewmodel

import androidx.lifecycle.viewModelScope
import com.fanavacard.mobile.core.mvi.MviViewModel
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.application.usecase.DetectBankUseCase
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardEvent
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardIntent
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddCardViewModel @Inject constructor(
    private val detectCardBank: DetectBankUseCase
) : MviViewModel<AddCardState, AddCardIntent, AddCardEvent, AddCardPartialChange>(
    initialState = AddCardState(),
    reducer = AddCardReducer
) {

    override fun onIntent(intent: AddCardIntent) {

        when (intent) {

            is AddCardIntent.CardNumberChanged -> {

                viewModelScope.launch {

                    val number: String = intent.number

                    reduce(AddCardPartialChange.NewCardNumber(number))

                    if (number.length == 6/*PanLengthToDetectBankPolicy(bank)*/) {  // TODO()

                        val bank: Bank = detectCardBank(number)

                        reduce(AddCardPartialChange.BankDetected(bank))
                    }
                }
            }
        }
    }
}
