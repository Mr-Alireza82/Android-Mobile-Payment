package com.fanavacard.mobile.features.card.infrastructure.mapper

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardEntity

fun CardData.toEntity(): CardEntity {
    return CardEntity(
        id = id.value,
        bank = bank.name,
        cardNumber = cardNumber.value,
        expireYear = expireDate.year,
        expireMonth = expireDate.month,
        ownerName = ownerName.value,
        defaultCard = defaultCard
    )
}
