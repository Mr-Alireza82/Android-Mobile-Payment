package com.fanavacard.mobile.features.card.infrastructure.mapper

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardData
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardEntity

fun CardEntity.toCardData(): CardData {
    return CardData(
        id = CardId(id),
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
