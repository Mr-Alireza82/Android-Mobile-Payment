package com.fanavacard.mobile.features.service.di

import com.fanavacard.mobile.features.service.domain.repository.ServiceRepository
import com.fanavacard.mobile.features.service.infrastructure.repository.ServiceRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class ServiceBindModule {

    @Binds
    abstract fun bindServiceRepository(impl: ServiceRepositoryImpl): ServiceRepository
}
