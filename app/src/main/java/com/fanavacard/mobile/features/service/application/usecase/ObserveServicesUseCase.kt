package com.fanavacard.mobile.features.service.application.usecase

import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.domain.repository.ServiceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveServicesUseCase @Inject constructor(
    private val repository: ServiceRepository
) {
    operator fun invoke(): Flow<List<ServiceModel>> = repository.observeServices()
}
