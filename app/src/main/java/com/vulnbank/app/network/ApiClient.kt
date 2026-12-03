package com.vulnbank.app.network

import android.util.Log
import java.security.SecureRandom
import java.security.cert.X509Certificate
import javax.net.ssl.*

/**
 * M5: Insecure Communication — cleartext HTTP, disabled cert validation, no pinning
 */
class ApiClient {

    // CWE-319: Cleartext HTTP traffic
    private val BASE_URL = "http://api.vulnbank.com/v1"

    // CWE-295: Improper Certificate Validation — trust all certs
    fun getUnsafeOkHttpClient(): OkHttpClientLike {
        val trustAllCerts = arrayOf<TrustManager>(object : X509TrustManager {
            override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {}
            override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {}
            override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
        })

        val sslContext = SSLContext.getInstance("TLS")
        sslContext.init(null, trustAllCerts, SecureRandom())

        return OkHttpClientLike(sslContext.socketFactory)
    }

    // CWE-919: Weak Hostname Verifier
    fun getWeakHostnameVerifier(): HostnameVerifier {
        return HostnameVerifier { _, _ -> true }  // accepts any hostname
    }

    // CWE-295: No certificate pinning
    fun makeRequest(endpoint: String, data: String): String {
        // No cert pinning configured — MITM possible
        val url = "$BASE_URL/$endpoint?data=$data"
        Log.d("API", "Request to: $url")
        return "response"
    }

    // M5: Sensitive data sent over HTTP
    fun sendCredentials(username: String, password: String) {
        val url = "http://api.vulnbank.com/auth/login?user=$username&pass=$password"
        Log.d("API", "Auth request: $url")
    }
}

// Stub for compilation
class OkHttpClientLike(val factory: SSLSocketFactory)
