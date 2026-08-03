package com.fanavacard.mobile

import com.fanavacard.mobile.application.startup.seed.SeedCardsUseCase
import javax.inject.Inject

class ReleaseSeedCardsUseCase @Inject constructor() : SeedCardsUseCase {

    override suspend fun invoke() {
        // do nothing
    }
}
