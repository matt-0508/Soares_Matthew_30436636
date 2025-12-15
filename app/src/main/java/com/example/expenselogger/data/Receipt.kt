package com.example.expenselogger.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "receipts")
data class Receipt(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val imageUri: String,
    val amount: Double,
    val timestampMillis: Long
)