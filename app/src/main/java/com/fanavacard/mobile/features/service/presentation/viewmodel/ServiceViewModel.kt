/*
package com.fanavacard.mobile.features.service.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import com.fanavacard.mobile.core.mvi.MviViewModel
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.application.usecase.DetectBankUseCase
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardEvent
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardIntent
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardState
import com.fanavacard.mobile.features.service.presentation.contract.ServiceEvent
import com.fanavacard.mobile.features.service.presentation.contract.ServiceIntent
import com.fanavacard.mobile.features.service.presentation.contract.ServiceState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ServiceViewModel @Inject constructor(

) : MviViewModel<ServiceState, ServiceIntent, ServiceEvent, ServicePartialChange>(
    initialState = ServiceState(),
    reducer = ServiceReducer
) {

    override fun onIntent(intent: ServiceIntent) {

        when (intent) {

        }
    }
}
*/
