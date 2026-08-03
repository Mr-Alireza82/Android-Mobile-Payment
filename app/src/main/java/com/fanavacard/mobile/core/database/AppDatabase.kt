package com.fanavacard.mobile.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.fanavacard.mobile.features.card.infrastructure.database.addCard.DetectBankDao
import com.fanavacard.mobile.features.card.infrastructure.database.addCard.DetectBankEntity
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardDao
import com.fanavacard.mobile.features.card.infrastructure.database.card.CardEntity

@Database(
   entities = [
      CardEntity::class,
      DetectBankEntity::class
              ],
   version = 1,
   exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

   abstract fun cardDao(): CardDao
   abstract fun detectBankDao(): DetectBankDao
}
