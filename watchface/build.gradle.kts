plugins {
    id("com.android.application")
}

android {
    namespace = "com.pixelatedtime.watchface"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.pixelatedtime.watchface"
        minSdk = 36
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        debug {
            isMinifyEnabled = true
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
