package com.example.expenselogger

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun AddReceiptDialog(
    onDismiss: () -> Unit,
    onSave: (Uri, Double) -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var amountText by remember { mutableStateOf("") }
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    val tempUriHolder = remember { TempImageHolder(context) }

    val takePicture = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (!success) {
            photoUri = null
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    val amt = amountText.toDoubleOrNull()
                    val uri = photoUri
                    if (uri != null && amt != null && amt >= 0.0) {
                        onSave(uri, amt)
                    }
                },
                enabled = photoUri != null && amountText.toDoubleOrNull()?.let { it >= 0.0 } == true
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
        title = { Text("New receipt") },
        text = {
            Column(Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Amount (£)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                Button(onClick = {
                    val uri = tempUriHolder.createImageUri()
                    photoUri = uri
                    takePicture.launch(uri)
                }) {
                    Text(if (photoUri == null) "Take photo" else "Retake photo")
                }
                Spacer(Modifier.height(12.dp))
                photoUri?.let { uri ->
                    AsyncImage(model = uri, contentDescription = "Preview", modifier = Modifier.height(160.dp).fillMaxWidth())
                }
            }
        }
    )
}