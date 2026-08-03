package com.fanavacard.mobile.features.card.infrastructure.database.addCard

import androidx.room.Dao
import androidx.room.Query

@Dao
interface DetectBankDao {

    @Query("SELECT * FROM detectBank WHERE startingPan = :startingPan")
    suspend fun detectBank(startingPan: String): DetectBankEntity?
}
