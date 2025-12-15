package com.example.expenselogger.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReceiptDao {
    @Query("SELECT * FROM receipts ORDER BY timestampMillis DESC")
    fun getAll(): Flow<List<Receipt>>

    @Insert
    suspend fun insert(receipt: Receipt)

    @Query("DELETE FROM receipts WHERE id = :id")
    suspend fun deleteById(id: Long)
}