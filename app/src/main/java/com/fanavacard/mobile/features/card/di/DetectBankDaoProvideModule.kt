package com.fanavacard.mobile.features.card.di

import com.fanavacard.mobile.core.database.AppDatabase
import com.fanavacard.mobile.features.card.infrastructure.database.addCard.DetectBankDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DetectBankDaoProvideModule {

    @Provides
    fun provideDetectCardDao(
        database: AppDatabase
    ): DetectBankDao = database.detectBankDao()
}
