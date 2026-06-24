plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Plugin KSP para el procesado de anotaciones de Room
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.examenfinaljunioangelrosario"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.examenfinaljunioangelrosario"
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    // Room
    implementation(libs.androidx.room.runtime)
    // Extensiones de Kotlin para Room
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.fragment)
    // Procesador de anotaciones de Room
    ksp(libs.androidx.room.compiler)

    //fragments
    implementation(libs.androidx.fragment.ktx)

    //maps
    implementation(libs.google.maps)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}