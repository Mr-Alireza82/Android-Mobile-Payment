package com.fanavacard.mobile.features.service.domain.model.aggregate

import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services

data class ServiceModel(
    val id: CardId,
    val label: Services
)
