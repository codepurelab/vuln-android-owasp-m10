plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.vulnbank.app"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.vulnbank.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes {
        debug {
            // M8: Security Misconfiguration — debuggable in release
            isDebuggable = true
        }
        release {
            // M8: debuggable left on in release build
            isDebuggable = true
            isMinifyEnabled = false
        }
    }
}

dependencies {
    // M2: Inadequate Supply Chain Security — outdated/vulnerable deps
    implementation("com.squareup.okhttp3:okhttp:3.12.0")       // CVE-2021-0341
    implementation("com.google.code.gson:gson:2.8.0")           // CVE-2022-25647
    implementation("commons-io:commons-io:2.4")                 // CVE-2021-29425
    implementation("com.squareup.retrofit2:retrofit:2.1.0")     // outdated
    implementation("com.github.AnyUser:untrusted-lib:1.0.0")   // M2: JitPack dep

    implementation("androidx.biometric:biometric:1.1.0")
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    implementation("androidx.security:security-crypto:1.0.0")
}

// M2: Insecure repository protocol + untrusted repo
repositories {
    maven { url = uri("http://insecure-repo.example.com/maven") }  // CWE-829: HTTP repo
    maven { url = uri("https://jitpack.io") }                       // untrusted repo
    mavenCentral()
    google()
}
