package com.fanavacard.mobile.features.card.domain.model.aggregate

import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardExpireDate
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardNumber
import com.fanavacard.mobile.features.card.domain.model.valueObject.CardOwnerName

data class CardData(

    val id: CardId,

    val bank: Bank,

    val cardNumber: CardNumber,

    val expireDate: CardExpireDate,

    val ownerName: CardOwnerName,

    val defaultCard: Boolean
)
