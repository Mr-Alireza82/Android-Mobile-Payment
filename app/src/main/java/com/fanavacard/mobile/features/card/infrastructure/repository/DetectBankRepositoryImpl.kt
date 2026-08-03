package com.fanavacard.mobile.features.card.infrastructure.repository

import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.repository.DetectBankRepository
import com.fanavacard.mobile.features.card.infrastructure.database.addCard.DetectBankDao
import com.fanavacard.mobile.features.card.infrastructure.mapper.detectBankEntityToBankDomainModel
import javax.inject.Inject

class DetectBankRepositoryImpl @Inject constructor(
    private val dao: DetectBankDao
) : DetectBankRepository {

    override suspend fun detectBank(startingPan: String): Bank {
        return dao.detectBank(startingPan)?.detectBankEntityToBankDomainModel() ?: Bank.UNKNOWN
    }
}
