package com.fanavacard.mobile.features.service.infrastructure.mapper

import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceRegistrationModel
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services
import com.fanavacard.mobile.features.service.infrastructure.database.ServiceEntity

fun ServiceEntity.toServiceRegistrationModel(): ServiceRegistrationModel {
    return ServiceRegistrationModel(
        label = Services.valueOf(service)
    )
}
