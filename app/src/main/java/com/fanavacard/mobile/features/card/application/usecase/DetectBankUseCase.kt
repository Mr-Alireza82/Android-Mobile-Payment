package com.fanavacard.mobile.features.card.application.usecase

import com.fanavacard.mobile.features.card.domain.model.policy.BankIdentificationPolicy
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.domain.repository.DetectBankRepository
import javax.inject.Inject

class DetectBankUseCase @Inject constructor(
    private val repository: DetectBankRepository
) {

    suspend operator fun invoke(
        pan: String
    ): Bank {

        if (pan.length < BankIdentificationPolicy.PAN_PREFIX_LENGTH) return Bank.UNKNOWN

        return repository.detectBank(pan.take(BankIdentificationPolicy.PAN_PREFIX_LENGTH))
    }
}
