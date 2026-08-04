package com.fanavacard.mobile.features.service.di

import com.fanavacard.mobile.core.database.AppDatabase
import com.fanavacard.mobile.features.service.infrastructure.database.ServiceDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceProvideModule {

    @Provides
    @Singleton
    fun provideServiceDao(
        database: AppDatabase
    ): ServiceDao = database.serviceDao()
}
