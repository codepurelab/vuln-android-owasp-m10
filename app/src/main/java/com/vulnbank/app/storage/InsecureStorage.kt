package com.vulnbank.app.storage

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import java.io.File
import java.io.FileOutputStream

/**
 * M9: Insecure Data Storage — SharedPreferences, plaintext files, world-readable
 */
class InsecureStorage(private val context: Context) {

    // CWE-312: Cleartext Storage of Sensitive Information
    fun storeSessionToken(token: String) {
        val prefs: SharedPreferences = context.getSharedPreferences("session", Context.MODE_PRIVATE)
        prefs.edit().putString("auth_token", token).apply()  // plaintext in XML
    }

    fun storeFinancialData(accountNumber: String, balance: String, pin: String) {
        val prefs = context.getSharedPreferences("financial_data", Context.MODE_PRIVATE)
        prefs.edit()
            .putString("account_number", accountNumber)
            .putString("balance", balance)
            .putString("pin", pin)         // CWE-312: PIN in SharedPreferences
            .apply()
    }

    // M9: Writing sensitive data to plaintext file on external storage
    fun saveBankStatement(accountId: String, transactions: String) {
        val file = File(context.getExternalFilesDir(null), "statement_$accountId.txt")
        FileOutputStream(file).use { it.write(transactions.toByteArray()) }
    }

    // M9: SQLite database without encryption
    fun createUnencryptedDb() {
        val db = context.openOrCreateDatabase("transactions.db", Context.MODE_PRIVATE, null)
        db.execSQL("CREATE TABLE IF NOT EXISTS txn (id TEXT, card TEXT, amount REAL, pin TEXT)")
        // No SQLCipher, no encryption — raw SQLite
    }

    // M9: Logging database contents
    fun debugDump() {
        val prefs = context.getSharedPreferences("financial_data", Context.MODE_PRIVATE)
        val pin = prefs.getString("pin", "")
        Log.d("DEBUG", "Stored PIN: $pin")  // CWE-532
    }
}
