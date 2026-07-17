plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "dev.houssemlgh.backgroundvideorecorder"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "dev.houssemlgh.backgroundvideorecorder"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    // -----------------------------------------------------------------------
    // Core Android
    // -----------------------------------------------------------------------

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.service)
    implementation(libs.kotlinx.coroutines.android)

    // -----------------------------------------------------------------------
    // Compose
    // -----------------------------------------------------------------------

    implementation(platform(libs.androidx.compose.bom))

    implementation(libs.androidx.activity.compose)
    implementation(libs.bundles.compose)

    // -----------------------------------------------------------------------
    // ViewModel
    // -----------------------------------------------------------------------

    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // -----------------------------------------------------------------------
    // Navigation
    // -----------------------------------------------------------------------

    implementation(libs.androidx.navigation.compose)

    // -----------------------------------------------------------------------
    // Image Loading
    // -----------------------------------------------------------------------

    implementation(libs.coil.compose)

    // -----------------------------------------------------------------------
    // CameraX
    // -----------------------------------------------------------------------

    implementation(libs.bundles.camerax)

    // -----------------------------------------------------------------------
    // Room
    // -----------------------------------------------------------------------

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    // -----------------------------------------------------------------------
    // Background Work
    // -----------------------------------------------------------------------

    implementation(libs.androidx.work.runtime.ktx)

    // -----------------------------------------------------------------------
    // Unit Tests
    // -----------------------------------------------------------------------

    testImplementation(libs.junit)

    // -----------------------------------------------------------------------
    // Android Tests
    // -----------------------------------------------------------------------

    androidTestImplementation(platform(libs.androidx.compose.bom))

    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    // -----------------------------------------------------------------------
    // Debug
    // -----------------------------------------------------------------------

    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
