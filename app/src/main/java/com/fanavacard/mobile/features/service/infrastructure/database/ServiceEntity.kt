package com.fanavacard.mobile.features.service.infrastructure.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "services")
data class ServiceEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val service: String
)
