package com.fanavacard.mobile.features.card.infrastructure.mapper

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardEntity

fun CardEntity.toCardRegistration(): CardRegistration {
    return CardRegistration(
        bank = Bank.valueOf(bank),
        cardNumber = CardNumber(cardNumber),
        expireDate = CardExpireDate(
            year = expireYear,
            month = expireMonth
        ),
        ownerName = CardOwnerName(ownerName),
        defaultCard = defaultCard
    )
}
