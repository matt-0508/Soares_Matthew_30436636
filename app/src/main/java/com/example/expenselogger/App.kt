package com.example.expenselogger

import android.app.Application
import com.example.expenselogger.data.AppDatabase
import com.example.expenselogger.data.ReceiptRepository

class App : Application() {
    lateinit var repo: ReceiptRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val db = AppDatabase.get(this)
        repo = ReceiptRepository(db.receiptDao())
    }
}