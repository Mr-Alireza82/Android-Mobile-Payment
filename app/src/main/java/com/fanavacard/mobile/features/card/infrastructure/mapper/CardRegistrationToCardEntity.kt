package com.fanavacard.mobile.features.card.infrastructure.mapper

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardEntity

fun CardRegistration.toEntity(): CardEntity {
    return CardEntity(
        bank = bank.name,
        cardNumber = cardNumber.value,
        expireYear = expireDate.year,
        expireMonth = expireDate.month,
        ownerName = ownerName.value,
        defaultCard = defaultCard
    )
}
