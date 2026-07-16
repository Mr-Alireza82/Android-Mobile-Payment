package com.fanavacard.mobile.features.card.infrastructure.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cards")
data class CardEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val bank: String,

    val cardNumber: String,

    val expireYear: Int,

    val expireMonth: Int,

    val ownerName: String
)
