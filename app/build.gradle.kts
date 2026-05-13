plugins {
    alias(libs.plugins.android.application)
    id("org.jetbrains.kotlin.plugin.compose")
    // ✅ IMPORTANT
    id("com.google.gms.google-services")
}
android {
    namespace = "com.womenssaloon99.womenssaloon99"
    compileSdk {
        version = release(36)
    }
    defaultConfig {
        applicationId = "com.womenssaloon99.womenssaloon99"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    // =========================
    // Compose BOM
    // =========================
    implementation(platform("androidx.compose:compose-bom:2024.10.01"))

    // =========================
    // Compose UI
    // =========================
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // Material 3
    implementation("androidx.compose.material3:material3")

    // =========================
    // Activity Compose
    // =========================
    implementation("androidx.activity:activity-compose:1.9.2")

    // =========================
    // Lifecycle + MVVM
    // =========================
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.5")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.5")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.5")

    // =========================
    // Kotlin Coroutines
    // =========================
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // Firebase coroutine support
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.8.1")

    // =========================
    // Firebase BOM
    // =========================
    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))

    // Firebase Authentication
    implementation("com.google.firebase:firebase-auth-ktx")

    // =========================
    // Retrofit
    // =========================
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // =========================
    // OkHttp Logging
    // =========================
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // =========================
    // Coil Image Loading
    // =========================
    implementation("io.coil-kt:coil-compose:2.7.0")

    // =========================
    // Debug Tools
    // =========================
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

}