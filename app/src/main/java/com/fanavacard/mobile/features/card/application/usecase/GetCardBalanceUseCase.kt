// domain/usecase/GetCardBalanceUseCase.kt
package com.fanavacard.mobile.features.card.application.usecase

import com.fanavacard.mobile.core.money.domain.model.valueObject.Money
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.repository.CardRepository
import javax.inject.Inject

class GetCardBalanceUseCase @Inject constructor(
    private val repository: CardRepository
) {
    suspend operator fun invoke(cardId: CardId): Result<Money> = repository.getBalance(cardId)
}
