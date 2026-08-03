package com.fanavacard.mobile.features.card.di

import com.fanavacard.mobile.core.database.AppDatabase
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CardProvideModule {

    @Provides
    @Singleton
    fun provideCardDao(
        database: AppDatabase
    ): CardDao = database.cardDao()
}
