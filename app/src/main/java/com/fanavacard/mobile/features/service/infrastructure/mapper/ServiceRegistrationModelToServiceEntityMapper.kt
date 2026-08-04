package com.fanavacard.mobile.features.service.infrastructure.mapper

import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceRegistrationModel
import com.fanavacard.mobile.features.service.infrastructure.database.ServiceEntity

fun ServiceRegistrationModel.toServiceEntity(): ServiceEntity {
    return ServiceEntity(
        service = label.name
    )
}
