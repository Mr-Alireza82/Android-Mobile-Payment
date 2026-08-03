package com.fanavacard.mobile.features.card.infrastructure.database.card

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CardDao {

    @Insert
    suspend fun insertAll(cards: List<CardEntity>)

    @Query("SELECT COUNT(*) FROM cards")
    suspend fun count(): Int

    @Query("SELECT * FROM cards")
    fun observeAll(): Flow<List<CardEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun add(card: CardEntity): Long

    @Update
    suspend fun update(card: CardEntity)

    @Query("DELETE FROM cards WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("SELECT * FROM cards WHERE id = :id")
    suspend fun findById(id: Int): CardEntity?

    @Query("SELECT * FROM cards")
    suspend fun findAll(): List<CardEntity>
}
