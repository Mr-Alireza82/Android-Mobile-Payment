package com.fanavacard.mobile.features.service.infrastructure.repository

import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceRegistrationModel
import com.fanavacard.mobile.features.service.domain.repository.ServiceRepository
import com.fanavacard.mobile.features.service.infrastructure.database.ServiceDao
import com.fanavacard.mobile.features.service.infrastructure.mapper.toServiceEntity
import com.fanavacard.mobile.features.service.infrastructure.mapper.toServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ServiceRepositoryImpl @Inject constructor(
    private val serviceDao: ServiceDao
) : ServiceRepository {

    override fun observeServices(): Flow<List<ServiceModel>> {
        return serviceDao.observeAll().map { entities ->
            entities.map { it.toServiceModel() }
        }
    }

    override suspend fun add(service: ServiceRegistrationModel) {
        serviceDao.add(service.toServiceEntity())
    }

    override suspend fun update(service: ServiceModel) {
        serviceDao.update(service.toServiceEntity())
    }

    override suspend fun delete(id: CardId) {
        serviceDao.delete(id.value)
    }

    override suspend fun findById(id: CardId): ServiceModel? {
        return serviceDao
            .findById(id.value)
            ?.toServiceModel()
    }

    override suspend fun findAll(): List<ServiceModel> {
        return serviceDao
            .findAll()
            .map { it.toServiceModel() }
    }
}
