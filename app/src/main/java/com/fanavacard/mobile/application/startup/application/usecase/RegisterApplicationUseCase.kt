package com.fanavacard.mobile.application.startup.application.usecase

import com.fanavacard.mobile.application.startup.application.model.StartupTracker
import javax.inject.Inject

class RegisterApplicationUseCase @Inject constructor(
    private val startupTracker: StartupTracker
) {

    suspend operator fun invoke() {
        // register contexts
        // create app-wide references
        // setup SDK hooks
        // setup database singleton if needed

        startupTracker.markApplicationReady()
    }
}
