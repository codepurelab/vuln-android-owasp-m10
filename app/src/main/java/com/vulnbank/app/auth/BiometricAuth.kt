package com.vulnbank.app.auth

import android.content.Context
import android.util.Log
import androidx.biometric.BiometricPrompt

/**
 * M3: Insecure Authentication — weak biometric, client-side auth
 */
class BiometricAuth(private val context: Context) {

    // CWE-287: Biometric authentication without CryptoObject
    fun authenticateUser(callback: BiometricPrompt.AuthenticationCallback) {
        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Login")
            .setNegativeButtonText("Cancel")
            .setAllowedAuthenticators(BiometricPrompt.DEVICE_CREDENTIAL)  // CWE-327: weak
            .build()

        // M3: No CryptoObject — biometric result can be spoofed
        // biometricPrompt.authenticate(promptInfo)  // missing CryptoObject param
    }

    // CWE-602: Client-Side Authorization — role check on client
    fun isAdmin(userRole: String): Boolean {
        // Authorization decision made entirely on client side
        return userRole == "admin" || userRole == "superuser"
    }

    // M3: Token validation on client only
    fun validateToken(token: String): Boolean {
        // No server-side validation — just checks format
        return token.startsWith("eyJ") && token.split(".").size == 3
    }
}
