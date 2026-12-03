# VulnBank Android — OWASP Mobile Top 10 (2024) Test App

**⚠️ INTENTIONALLY VULNERABLE — for SAST testing only. Do NOT deploy.**

A realistic banking app that contains vulnerabilities mapped to every category
of the OWASP Mobile Top 10 (2024):

| OWASP | Category | Files |
|-------|----------|-------|
| M1 | Improper Credential Usage | `CredentialManager.kt` |
| M2 | Inadequate Supply Chain Security | `build.gradle.kts` |
| M3 | Insecure Authentication/Authorization | `BiometricAuth.kt` |
| M4 | Insufficient Input/Output Validation | `UserRepository.kt` |
| M5 | Insecure Communication | `ApiClient.kt`, `network_security_config.xml` |
| M6 | Inadequate Privacy Controls | `PrivacyLogger.kt` |
| M7 | Insufficient Binary Protections | `build.gradle.kts` (minify off) |
| M8 | Security Misconfiguration | `AndroidManifest.xml`, `WebViewActivity.kt` |
| M9 | Insecure Data Storage | `InsecureStorage.kt` |
| M10 | Insufficient Cryptography | `WeakCrypto.kt` |
