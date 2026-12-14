plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.aptec.tool"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.aptec.tool"
        minSdk = 30
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
