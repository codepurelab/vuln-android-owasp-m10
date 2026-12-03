package com.vulnbank.app.crypto

import java.security.MessageDigest
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec
import javax.crypto.spec.IvParameterSpec
import android.util.Base64

/**
 * M10: Insufficient Cryptography — weak algorithms, hardcoded keys, ECB mode
 */
class WeakCrypto {

    // CWE-327: Hardcoded encryption key
    private val ENCRYPTION_KEY = "1234567890abcdef"
    private val HARDCODED_IV = "abcdef1234567890"

    // CWE-327: DES — broken cipher
    fun encryptWithDES(data: String): ByteArray {
        val key = SecretKeySpec("12345678".toByteArray(), "DES")
        val cipher = Cipher.getInstance("DES/ECB/PKCS5Padding")  // ECB mode!
        cipher.init(Cipher.ENCRYPT_MODE, key)
        return cipher.doFinal(data.toByteArray())
    }

    // CWE-327: AES with ECB mode (no IV, pattern leaks)
    fun encryptWithAES_ECB(data: String): ByteArray {
        val key = SecretKeySpec(ENCRYPTION_KEY.toByteArray(), "AES")
        val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")  // ECB mode — insecure
        cipher.init(Cipher.ENCRYPT_MODE, key)
        return cipher.doFinal(data.toByteArray())
    }

    // CWE-327: AES-CBC with hardcoded IV
    fun encryptWithHardcodedIV(data: String): ByteArray {
        val key = SecretKeySpec(ENCRYPTION_KEY.toByteArray(), "AES")
        val iv = IvParameterSpec(HARDCODED_IV.toByteArray())  // static IV
        val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
        cipher.init(Cipher.ENCRYPT_MODE, key, iv)
        return cipher.doFinal(data.toByteArray())
    }

    // CWE-328: MD5 for password hashing — broken
    fun hashPassword(password: String): String {
        val md = MessageDigest.getInstance("MD5")  // weak hash
        return md.digest(password.toByteArray()).joinToString("") { "%02x".format(it) }
    }

    // CWE-328: SHA1 — also weak
    fun hashToken(token: String): String {
        val md = MessageDigest.getInstance("SHA-1")  // weak
        return md.digest(token.toByteArray()).joinToString("") { "%02x".format(it) }
    }

    // M10: Storing key material alongside encrypted data
    fun encryptAndStore(data: String): Map<String, String> {
        val encrypted = encryptWithAES_ECB(data)
        return mapOf(
            "encrypted" to Base64.encodeToString(encrypted, Base64.DEFAULT),
            "key" to ENCRYPTION_KEY,       // key stored with data!
            "algorithm" to "AES/ECB"
        )
    }
}
