/*
package com.fanavacard.mobile.application.startup.debug

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardDao
import com.fanavacard.mobile.features.card.infrastructure.mapper.toEntity
import javax.inject.Inject

class SeedDebugCardsUseCase @Inject constructor(
    private val cardDao: CardDao
) {

    suspend operator fun invoke() {

        // Don't seed twice
        if (cardDao.count() > 0) return

        val cards = listOf(
            CardRegistration(
                bank = Bank.FANAVA,
                cardNumber = CardNumber("6037991234567890"),
                expireDate = CardExpireDate(2028, 12),
                ownerName = CardOwnerName("John Doe")
            ),
            CardRegistration(
                bank = Bank.MELLI,
                cardNumber = CardNumber("6037999876543210"),
                expireDate = CardExpireDate(2027, 10),
                ownerName = CardOwnerName("Jane Smith")
            ),
            CardRegistration(
                bank = Bank.BLUBANK,
                cardNumber = CardNumber("6219861111222233"),
                expireDate = CardExpireDate(2029, 5),
                ownerName = CardOwnerName("Alex Johnson")
            )
        )

        cardDao.insertAll(cards.map { it.toEntity() })
    }
}
*/
