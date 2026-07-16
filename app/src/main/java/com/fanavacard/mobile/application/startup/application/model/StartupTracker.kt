package com.fanavacard.mobile.application.startup.application.model

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StartupTracker @Inject constructor() {

    private val _applicationReady = MutableStateFlow(false)
    val applicationReady = _applicationReady.asStateFlow()

    private val _activityReady = MutableStateFlow(false)
    val activityReady = _activityReady.asStateFlow()

    fun markApplicationReady() {
        _applicationReady.value = true
    }

    fun markActivityReady() {
        _activityReady.value = true
    }

    fun resetActivityReady() {
        _activityReady.value = false
    }
}
