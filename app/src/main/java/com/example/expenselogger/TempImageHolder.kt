package com.example.expenselogger

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import java.text.SimpleDateFormat
import java.util.Locale

class TempImageHolder(private val context: Context) {
    fun createImageUri(): Uri {
        val dir = File(context.cacheDir, "images")
        if (!dir.exists()) dir.mkdirs()
        val name = "receipt_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.UK).format(System.currentTimeMillis())}.jpg"
        val file = File(dir, name)
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }
}