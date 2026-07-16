package com.fanavacard.mobile.application.startup.presenation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fanavacard.mobile.application.startup.application.usecase.InitializeApplicationUseCase
import com.fanavacard.mobile.application.startup.presenation.model.valueObject.StartupState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ActivityStartupViewModel @Inject constructor(
    private val initializeApplicationUseCase: InitializeApplicationUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<StartupState>(StartupState.Loading)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            runCatching {
                initializeApplicationUseCase()
            }.onSuccess {
                _state.value = StartupState.Ready
            }.onFailure { error ->
                _state.value = StartupState.Error(error)
            }
        }
    }
}
