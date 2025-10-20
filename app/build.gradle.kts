plugins {
    alias(libs.plugins.android.application)
    //highlight-start
    alias(libs.plugins.android.kotlin) // Change this line
    //highlight-end
}

android {
    namespace = "com.example.skynow"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.skynow"
        minSdk = 26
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

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // ... your dependencies
}
