package com.fanavacard.mobile.features.card.application.usecase

import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.domain.repository.CardRepository
import javax.inject.Inject

class AddCardUseCase @Inject constructor(
    private val repository: CardRepository
) {

    suspend operator fun invoke(
        card: CardRegistration
    ) {
        repository.add(card)
    }
}
