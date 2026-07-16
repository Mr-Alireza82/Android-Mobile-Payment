package com.fanavacard.mobile.application

import android.app.Application
import com.fanavacard.mobile.application.startup.application.usecase.RegisterApplicationUseCase
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class FanavaApplication : Application() {

    @Inject
    lateinit var registerApplicationUseCase: RegisterApplicationUseCase

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()

        applicationScope.launch {
            registerApplicationUseCase()
        }
    }
}
