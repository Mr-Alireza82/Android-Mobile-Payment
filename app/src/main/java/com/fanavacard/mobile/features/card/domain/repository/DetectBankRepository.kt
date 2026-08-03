package com.fanavacard.mobile.features.card.domain.repository

import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

interface DetectBankRepository {

    suspend fun detectBank(startingPan: String): Bank
}
