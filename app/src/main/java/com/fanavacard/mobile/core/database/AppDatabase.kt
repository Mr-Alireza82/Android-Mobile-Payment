package com.fanavacard.mobile.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.fanavacard.mobile.features.card.infrastructure.database.CardDao
import com.fanavacard.mobile.features.card.infrastructure.database.CardEntity

@Database(
   entities = [CardEntity::class],
   version = 1,
   exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

   abstract fun cardDao(): CardDao
}
