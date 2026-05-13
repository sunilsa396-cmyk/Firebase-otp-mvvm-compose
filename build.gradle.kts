plugins {

    alias(libs.plugins.android.application) apply false

    // Compose Plugin
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false

    // ✅ Firebase Google Services Plugin
    id("com.google.gms.google-services") version "4.4.2" apply false
}