package com.fanavacard.mobile.features.card.infrastructure.repository

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.model.valueObject.Balance
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName
import com.fanavacard.mobile.features.card.domain.repository.CardRepository
import com.fanavacard.mobile.features.card.infrastructure.database.CardDao
import com.fanavacard.mobile.features.card.infrastructure.mapper.toCardData
import com.fanavacard.mobile.features.card.infrastructure.mapper.toEntity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.math.BigDecimal
import javax.inject.Inject

class CardRepositoryImpl @Inject constructor(
    private val cardDao: CardDao
) : CardRepository {

    private val cards = MutableStateFlow(
        listOf(
            CardData(
                id = CardId(1),
                bank = Bank.BLUBANK, // TODO: real Bank value
                cardNumber = CardNumber("6104337812345678"), // TODO: real ctor
                expireDate = CardExpireDate(2026, 7), // TODO: real ctor
                ownerName = CardOwnerName("Sara Ahmadi") // TODO: real ctor
            ),
            CardData(
                id = CardId(2),
                bank = Bank.MELLI, // TODO
                cardNumber = CardNumber("6219861234567890"), // TODO
                expireDate = CardExpireDate(1406, 4), // TODO
                ownerName = CardOwnerName("Nazanin Rostami") // TODO
            )
        )
    )

    override fun observeCards(): Flow<List<CardData>> = cards.asStateFlow()

    override suspend fun getBalance(cardId: CardId): Result<Balance> {
        delay(600) // lets you actually see BalanceUiState.Loading
        return Result.success(Balance(amount = BigDecimal("4250000"), currencyCode = "IRR"))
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
