plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "me.imzefri.autofreezesave"
    compileSdk = 35
    defaultConfig {
        applicationId = "me.imzefri.autofreezesave"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "0.1.0"
    }
}
