package com.vulnbank.app.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

/**
 * M4: Insufficient Input/Output Validation — SQLi, command injection, log injection
 */
class UserRepository(context: Context) : SQLiteOpenHelper(context, "vulnbank.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY, name TEXT, email TEXT, balance REAL)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    // CWE-89: SQL Injection — raw query with string concatenation
    fun findUser(username: String): String? {
        val db = readableDatabase
        val query = "SELECT * FROM users WHERE name = '$username'"  // SQLi
        val cursor = db.rawQuery(query, null)
        return if (cursor.moveToFirst()) cursor.getString(1) else null
    }

    // CWE-89: SQL Injection in Room-style raw query
    fun transferFunds(fromAccount: String, toAccount: String, amount: String) {
        val db = writableDatabase
        db.execSQL("UPDATE accounts SET balance = balance - $amount WHERE id = '$fromAccount'")
        db.execSQL("UPDATE accounts SET balance = balance + $amount WHERE id = '$toAccount'")
    }

    // CWE-78: Command Injection
    fun exportData(filename: String) {
        val cmd = "sqlite3 /data/data/com.vulnbank.app/databases/vulnbank.db .dump > $filename"
        Runtime.getRuntime().exec(cmd)
    }

    // CWE-532: Log Injection — sensitive data in logs
    fun logTransaction(userId: String, amount: String, cardNumber: String) {
        Log.d("TRANSACTION", "User: $userId transferred $amount from card $cardNumber")
    }

    // CWE-22: Path Traversal
    fun readUserFile(basePath: String, userInput: String): ByteArray {
        val filePath = "$basePath/$userInput"  // no sanitization
        return java.io.File(filePath).readBytes()
    }
}
