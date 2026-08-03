package com.fanavacard.mobile

import com.fanavacard.mobile.application.startup.seed.SeedCardsUseCase
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class ReleaseSeedCardModule {

    @Binds
    abstract fun bindSeed(
        impl: ReleaseSeedCardsUseCase
    ): SeedCardsUseCase
}
