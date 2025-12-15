package com.example.expenselogger.data

import kotlinx.coroutines.flow.Flow

class ReceiptRepository(private val dao: ReceiptDao) {
    val receipts: Flow<List<Receipt>> = dao.getAll()

    suspend fun add(imageUri: String, amount: Double, timestamp: Long) {
        dao.insert(Receipt(imageUri = imageUri, amount = amount, timestampMillis = timestamp))
    }

    suspend fun delete(id: Long) = dao.deleteById(id)
}