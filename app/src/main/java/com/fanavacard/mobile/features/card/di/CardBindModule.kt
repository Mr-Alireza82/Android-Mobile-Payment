package com.fanavacard.mobile.features.card.di

import com.fanavacard.mobile.features.card.domain.repository.CardRepository
import com.fanavacard.mobile.features.card.infrastructure.repository.CardRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class CardBindModule {

    @Binds
    abstract fun bindCardRepository(impl: CardRepositoryImpl): CardRepository
}
