package com.fanavacard.mobile.features.card.domain.repository

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.model.valueObject.Balance
import kotlinx.coroutines.flow.Flow

interface CardRepository {

    fun observeCards(): Flow<List<CardData>>

    suspend fun getBalance(cardId: CardId): Result<Balance>

    suspend fun add(card: CardRegistration)

    suspend fun update(card: CardData)

    suspend fun delete(id: CardId)

    suspend fun findById(id: CardId): CardData?

    suspend fun findAll(): List<CardData>
}
