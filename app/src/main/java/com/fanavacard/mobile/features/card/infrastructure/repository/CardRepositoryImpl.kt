package com.fanavacard.mobile.features.card.infrastructure.repository

import com.fanavacard.mobile.core.money.domain.model.valueObject.Currency
import com.fanavacard.mobile.core.money.domain.model.valueObject.Money
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.repository.CardRepository
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardDao
import com.fanavacard.mobile.features.card.infrastructure.mapper.toCardData
import com.fanavacard.mobile.features.card.infrastructure.mapper.toEntity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal
import javax.inject.Inject

class CardRepositoryImpl @Inject constructor(
    private val cardDao: CardDao
) : CardRepository {

    override fun observeCards(): Flow<List<CardData>> {
        return cardDao.observeAll().map { entities ->
            entities.map { it.toCardData() }
        }
    }

    override suspend fun getBalance(cardId: CardId): Result<Money> {
        delay(600) // lets you actually see BalanceUiState.Loading
        return Result.success(Money.of(amount = BigDecimal("4250000"), currency = Currency.IRR))
    }

    override suspend fun add(card: CardRegistration) {
        cardDao.add(card.toEntity())
    }

    override suspend fun update(card: CardData) {
        cardDao.update(card.toEntity())
    }

    override suspend fun delete(id: CardId) {
        cardDao.delete(id.value)
    }

    override suspend fun findById(id: CardId): CardData? {
        return cardDao
            .findById(id.value)
            ?.toCardData()
    }

    override suspend fun findAll(): List<CardData> {
        return cardDao
            .findAll()
            .map { it.toCardData() }
    }
}
