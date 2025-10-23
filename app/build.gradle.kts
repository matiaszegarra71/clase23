plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.clase23"
    compileSdk = 34   // ✅ corregido (no se usa 'release(36)')

    defaultConfig {
        applicationId = "com.example.clase23"
        minSdk = 24
        targetSdk = 34   // ✅ versión estable y compatible con Maps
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // ✅ Google Maps (importante para SupportMapFragment y GoogleMap)
    implementation("com.google.android.gms:play-services-maps:18.1.0")
}
