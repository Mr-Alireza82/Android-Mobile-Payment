/*
package com.fanavacard.mobile.application.startup.presenation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fanavacard.mobile.application.startup.application.usecase.InitializeApplicationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StartupViewModel @Inject constructor(
    private val initializeApplication: InitializeApplicationUseCase
) : ViewModel() {

    private val _isReady =
        MutableStateFlow(false)

    val isReady =
        _isReady.asStateFlow()

    init {

        viewModelScope.launch {

            initializeApplication()

            _isReady.value = true
        }
    }
}
*/
