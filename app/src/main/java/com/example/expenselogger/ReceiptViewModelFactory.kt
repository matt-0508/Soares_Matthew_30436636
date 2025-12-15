package com.example.expenselogger

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.expenselogger.data.ReceiptRepository

class ReceiptViewModelFactory(private val repo: ReceiptRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ReceiptViewModel(repo) as T
    }
}