package com.vulnbank.app.utils

import android.content.Context
import android.util.Log
import java.io.File

/**
 * M6: Inadequate Privacy Controls — PII logging, unprotected file storage
 */
class PrivacyLogger(private val context: Context) {

    // CWE-532: Logging PII
    fun logUserActivity(userId: String, email: String, ssn: String, location: String) {
        Log.d("ANALYTICS", "User $userId ($email) SSN: $ssn at location: $location")
        Log.i("TRACKING", "GPS coordinates: $location for user $email")
    }

    // M6: Writing PII to external storage without encryption
    fun saveUserProfile(name: String, email: String, phone: String, address: String) {
        val file = File(context.getExternalFilesDir(null), "user_profile.txt")
        file.writeText("""
            Name: $name
            Email: $email
            Phone: $phone
            Address: $address
        """.trimIndent())
    }

    // M6: Clipboard data exposure
    fun copyToClipboard(sensitiveData: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE)
                as android.content.ClipboardManager
        val clip = android.content.ClipData.newPlainText("data", sensitiveData)
        clipboard.setPrimaryClip(clip)
    }

    // M6: Analytics with PII
    fun trackPurchase(userId: String, creditCard: String, amount: Double) {
        Log.d("PURCHASE", "User $userId card=$creditCard amount=$amount")
    }
}
