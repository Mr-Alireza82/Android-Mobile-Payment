package com.fanavacard.mobile.features.service.domain.repository

import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceRegistrationModel
import kotlinx.coroutines.flow.Flow

interface ServiceRepository {

    fun observeServices(): Flow<List<ServiceModel>>

    suspend fun add(service: ServiceRegistrationModel)

    suspend fun update(service: ServiceModel)

    suspend fun delete(id: CardId)

    suspend fun findById(id: CardId): ServiceModel?

    suspend fun findAll(): List<ServiceModel>
}
