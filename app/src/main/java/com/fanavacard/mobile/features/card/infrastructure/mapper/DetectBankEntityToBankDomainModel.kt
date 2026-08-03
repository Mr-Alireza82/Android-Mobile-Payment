package com.fanavacard.mobile.features.card.infrastructure.mapper

import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.infrastructure.database.addCard.DetectBankEntity

fun DetectBankEntity.detectBankEntityToBankDomainModel(): Bank {
    return Bank.valueOf(bank)
}
