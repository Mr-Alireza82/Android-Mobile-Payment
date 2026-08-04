package com.fanavacard.mobile.features.service.infrastructure.mapper

import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.infrastructure.database.ServiceEntity

fun ServiceModel.toServiceEntity(): ServiceEntity {
    return ServiceEntity(
        id = id.value,
        service = label.name
    )
}
