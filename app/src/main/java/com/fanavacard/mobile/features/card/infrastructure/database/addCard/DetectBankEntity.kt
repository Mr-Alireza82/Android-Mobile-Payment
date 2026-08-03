package com.fanavacard.mobile.features.card.infrastructure.database.addCard

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "detectBank")
data class DetectBankEntity(

    @PrimaryKey
    val startingPan: String,

    val bank: String,
)
