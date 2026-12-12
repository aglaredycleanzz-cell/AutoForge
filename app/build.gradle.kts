plugins {
    id("com.android.application")
}

android {
    namespace = "com.autoforge.mobile"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.autoforge.mobile"
        minSdk = 24
        targetSdk = 35
        versionCode = 3
        versionName = "0.2.1"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}