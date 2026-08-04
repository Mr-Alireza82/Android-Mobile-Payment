package com.fanavacard.mobile.features.service.infrastructure.mapper

import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services
import com.fanavacard.mobile.features.service.infrastructure.database.ServiceEntity

fun ServiceEntity.toServiceModel(): ServiceModel {
    return ServiceModel(
        id = CardId(id),
        label = Services.valueOf(service)
    )
}
