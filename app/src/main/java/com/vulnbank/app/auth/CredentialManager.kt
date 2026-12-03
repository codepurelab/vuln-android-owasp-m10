package com.vulnbank.app.auth

import android.content.Context
import android.content.SharedPreferences
import android.util.Log

/**
 * M1: Improper Credential Usage — hardcoded secrets, stored in plaintext
 */
class CredentialManager(private val context: Context) {

    // CWE-798: Hardcoded API keys and secrets
    private val API_KEY = "sk-proj-abc123def456ghi789jkl012mno345pqr678stu901vwx234"
    private val AWS_SECRET_KEY = "AKIAIOSFODNN7EXAMPLE/wJalrXUtnFEMI/K7MDENG/bPxRfiCY"
    private val DATABASE_PASSWORD = "SuperSecret!DB_Pass2024"
    private val JWT_SECRET = "my-jwt-signing-secret-key-do-not-share"
    private val FIREBASE_TOKEN = "AIzaSyB-FAKE-TOKEN-FOR-TESTING-12345"

    // M1: Credentials stored in SharedPreferences (plaintext)
    fun saveCredentials(username: String, password: String) {
        val prefs = context.getSharedPreferences("user_creds", Context.MODE_PRIVATE)
        prefs.edit()
            .putString("username", username)
            .putString("password", password)       // CWE-312: plaintext password
            .putString("auth_token", JWT_SECRET)   // CWE-312: plaintext token
            .apply()
    }

    // M1: Logging sensitive credentials
    fun authenticate(username: String, password: String): Boolean {
        Log.d("AUTH", "Login attempt: user=$username, pass=$password")  // CWE-532
        
        // Hardcoded admin backdoor
        if (username == "admin" && password == DATABASE_PASSWORD) {
            Log.i("AUTH", "Admin backdoor login with key: $API_KEY")   // CWE-532
            return true
        }
        return false
    }

    fun getApiKey(): String = API_KEY
}
