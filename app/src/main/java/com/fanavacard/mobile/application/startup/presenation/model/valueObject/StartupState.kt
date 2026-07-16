package com.fanavacard.mobile.application.startup.presenation.model.valueObject

sealed interface StartupState {
    data object Loading : StartupState
    data object Ready : StartupState
    data class Error(val throwable: Throwable) : StartupState
}
