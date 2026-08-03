package com.fanavacard.mobile.features.card.di

import com.fanavacard.mobile.features.card.domain.repository.DetectBankRepository
import com.fanavacard.mobile.features.card.infrastructure.repository.DetectBankRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DetectBankRepositoryBindModule {

    @Binds
    @Singleton
    abstract fun bindDetectBankRepository(
        impl: DetectBankRepositoryImpl
    ): DetectBankRepository
}
