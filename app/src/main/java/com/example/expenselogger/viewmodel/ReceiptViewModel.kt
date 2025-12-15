package com.example.expenselogger.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class UiState(
    val receipts: List<Any> = emptyList(),
    val total: Double = 0.0
)

class ReceiptViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    fun addReceipt(path: String, amount: Double) {
        // TODO: Implement this
    }
}