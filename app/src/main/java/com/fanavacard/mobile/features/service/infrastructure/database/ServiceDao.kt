package com.fanavacard.mobile.features.service.infrastructure.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ServiceDao {

    @Insert
    suspend fun insertAll(service: List<ServiceEntity>)

    @Query("SELECT COUNT(*) FROM services")
    suspend fun count(): Int

    @Query("SELECT * FROM services")
    fun observeAll(): Flow<List<ServiceEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun add(service: ServiceEntity): Long

    @Update
    suspend fun update(service: ServiceEntity)

    @Query("DELETE FROM services WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("SELECT * FROM services WHERE id = :id")
    suspend fun findById(id: Int): ServiceEntity?

    @Query("SELECT * FROM services")
    suspend fun findAll(): List<ServiceEntity>
}
