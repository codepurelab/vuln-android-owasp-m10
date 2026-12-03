package com.vulnbank.app.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient

/**
 * M8: Security Misconfiguration — exported components, WebView misconfig, debug on
 * Also covers M4 (WebView injection) and open redirect
 */
class WebViewActivity {

    // CWE-601: Open Redirect via WebView — loads any URL from intent
    fun loadFromIntent(intent: Intent, webView: WebView) {
        val url = intent.getStringExtra("url")  // attacker-controlled
        if (url != null) {
            webView.loadUrl(url)  // CWE-601: open redirect, possible phishing
        }
    }

    // M8: Dangerous WebView settings
    fun configureWebView(webView: WebView) {
        val settings: WebSettings = webView.settings
        settings.javaScriptEnabled = true          // XSS risk
        settings.allowFileAccess = true            // file:// access
        settings.allowUniversalAccessFromFileURLs = true  // M8: universal access
        settings.allowFileAccessFromFileURLs = true       // M8: cross-file access
        settings.domStorageEnabled = true
        settings.setGeolocationEnabled(true)       // M6: location without consent
    }

    // M8: JavaScript interface exposing sensitive methods
    fun addJsInterface(webView: WebView) {
        webView.addJavascriptInterface(BridgeInterface(), "AndroidBridge")
    }

    // M8: Exported deep link handler — no validation
    fun handleDeepLink(uri: Uri) {
        val path = uri.lastPathSegment  // attacker-controlled
        val token = uri.getQueryParameter("token")
        // No origin validation — any app can invoke this
    }
}

class BridgeInterface {
    @android.webkit.JavascriptInterface
    fun getToken(): String = "eyJhbGciOiJIUzI1NiJ9.secret.token"

    @android.webkit.JavascriptInterface
    fun executeCommand(cmd: String) {
        Runtime.getRuntime().exec(cmd)  // CWE-78 via JS bridge
    }
}
