package com.fanavacard.mobile.application.startup.application.usecase

import com.fanavacard.mobile.application.startup.application.model.StartupTracker
import javax.inject.Inject

class InitializeApplicationUseCase @Inject constructor(
    private val startupTracker: StartupTracker,
    /*private val merchantRepository: MerchantRepository*/
) {

    suspend operator fun invoke() {
        // load merchant cache
        // restore session
        // load config
        // initialize feature state

        startupTracker.markActivityReady()
    }
}
