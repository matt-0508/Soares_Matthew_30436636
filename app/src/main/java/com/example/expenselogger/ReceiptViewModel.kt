package com.example.expenselogger

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expenselogger.data.Receipt
import com.example.expenselogger.data.ReceiptRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class UiState(
    val receipts: List<Receipt> = emptyList(),
    val total: Double = 0.0
)

class ReceiptViewModel(private val repo: ReceiptRepository) : ViewModel() {

    val uiState: StateFlow<UiState> = repo.receipts
        .map { list -> UiState(receipts = list, total = list.sumOf { it.amount }) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UiState())

    fun addReceipt(imageUri: String, amount: Double) {
        viewModelScope.launch {
            repo.add(imageUri, amount, System.currentTimeMillis())
        }
    }

    fun deleteReceipt(id: Long) {
        viewModelScope.launch { repo.delete(id) }
    }
}