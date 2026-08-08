package com.fanavacard.mobile

import com.fanavacard.mobile.application.startup.seed.SeedCardsUseCase
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardDao
import com.fanavacard.mobile.features.card.infrastructure.mapper.toEntity
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceRegistrationModel
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services
import com.fanavacard.mobile.features.service.infrastructure.database.ServiceDao
import com.fanavacard.mobile.features.service.infrastructure.mapper.toServiceEntity
import javax.inject.Inject

class DebugSeedCardsUseCase @Inject constructor(
    private val cardDao: CardDao,
    private val serviceDao: ServiceDao,
) : SeedCardsUseCase {

    override suspend fun invoke() {
        loadCards()
        loadServices()
    }

    private suspend fun loadCards() {

        // Don't seed twice
        if (cardDao.count() > 0) return

        val cards = listOf(
            CardRegistration(
                bank = Bank.FANAVA,
                cardNumber = CardNumber("6037991234567890"),
                expireDate = CardExpireDate(2028, 12),
                ownerName = CardOwnerName("John Doe"),
                defaultCard = true
            ),
            CardRegistration(
                bank = Bank.MELLI,
                cardNumber = CardNumber("6037999876543210"),
                expireDate = CardExpireDate(2027, 10),
                ownerName = CardOwnerName("Jane Smith"),
                defaultCard = false
            ),
            CardRegistration(
                bank = Bank.BLUBANK,
                cardNumber = CardNumber("6219861111222233"),
                expireDate = CardExpireDate(2029, 5),
                ownerName = CardOwnerName("Alex Johnson"),
                defaultCard = false
            ),
            CardRegistration(
                bank = Bank.SADERAT,
                cardNumber = CardNumber("6219867771222233"),
                expireDate = CardExpireDate(2028, 8),
                ownerName = CardOwnerName("Alex Johnson"),
                defaultCard = false
            ),
            CardRegistration(
                bank = Bank.PASARGADd,
                cardNumber = CardNumber("6219861114422233"),
                expireDate = CardExpireDate(2026, 1),
                ownerName = CardOwnerName("Alex Johnson"),
                defaultCard = false
            ),
            CardRegistration(
                bank = Bank.TEJARAT,
                cardNumber = CardNumber("6219861122222233"),
                expireDate = CardExpireDate(2024, 2),
                ownerName = CardOwnerName("Alex Johnson"),
                defaultCard = false
            ),
            CardRegistration(
                bank = Bank.UNKNOWN,
                cardNumber = CardNumber("6219861551222233"),
                expireDate = CardExpireDate(2022, 7),
                ownerName = CardOwnerName("Alex Johnson"),
                defaultCard = false
            )
        )

        cardDao.insertAll(cards.map { it.toEntity() })
    }

    private suspend fun loadServices() {

        // Don't seed twice
        if (serviceDao.count() > 0) return

        val services = listOf(

            ServiceRegistrationModel(
                label = Services.KAHROBA
            ),

            ServiceRegistrationModel(
                label = Services.CARD_TO_CARD
            ),

            ServiceRegistrationModel(
                label = Services.INTERNET
            ),

            ServiceRegistrationModel(
                label = Services.CHARGE
            ),

            ServiceRegistrationModel(
                label = Services.RECEIPT
            ),

            ServiceRegistrationModel(
                label = Services.BALANCE
            )
        )

        serviceDao.insertAll(services.map { it.toServiceEntity() })
    }
}
