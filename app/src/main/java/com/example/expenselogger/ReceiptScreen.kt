package com.example.expenselogger

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReceiptScreen(viewModel: ReceiptViewModel) {
    val state by viewModel.uiState.collectAsState()

    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Expense Logger") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            TotalHeader(total = state.total)
            ReceiptList(
                receipts = state.receipts,
                onDelete = { id -> viewModel.deleteReceipt(id) }
            )
        }
    }

    if (showAddDialog) {
        AddReceiptDialog(
            onDismiss = { showAddDialog = false },
            onSave = { uri, amount ->
                viewModel.addReceipt(uri.toString(), amount)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun TotalHeader(total: Double) {
    val currency = NumberFormat.getCurrencyInstance(Locale.UK)
    Card(
        Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(text = "Total to claim", style = MaterialTheme.typography.titleMedium)
            Text(text = currency.format(total), style = MaterialTheme.typography.headlineMedium)
        }
    }
}

@Composable
fun ReceiptList(receipts: List<com.example.expenselogger.data.Receipt>, onDelete: (Long) -> Unit) {
    val df = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.UK)
    LazyColumn(Modifier.fillMaxSize()) {
        items(receipts, key = { it.id }) { r ->
            Card(Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = r.imageUri,
                        contentDescription = "Receipt image",
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Amount: £${"%.2f".format(r.amount)}", style = MaterialTheme.typography.titleMedium)
                        Text(df.format(java.util.Date(r.timestampMillis)), style = MaterialTheme.typography.bodyMedium)
                    }
                    IconButton(onClick = { onDelete(r.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            }
        }
    }
}