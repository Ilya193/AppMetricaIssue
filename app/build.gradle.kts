plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("io.appmetrica.analytics")
}

// Пример иерархической конфигурации из документации
// https://appmetrica.yandex.ru/docs/ru/sdk/android/analytics/android-gradle-plugin?tabs=defaultTabsGroup-ajmgyz6z_build.gradle.kts
android.buildTypes {
    named("release") {
        // варн
        // Suspicious receiver type; this does not apply to build types.
        // This will apply to a receiver of type Project, found in one of the enclosing lambdas.
        // Make sure it's declared in the right place in the file
        appmetrica {
            postApiKey.set("release-key")
            // плагин не сработает, так как применится значение из debug
            enable.set(true)
        }
    }
    named("debug") {
        // варн
        // Suspicious receiver type; this does not apply to build types.
        // This will apply to a receiver of type Project, found in one of the enclosing lambdas.
        // Make sure it's declared in the right place in the file
        appmetrica {
            enable.set(false)
        }
    }
}

android {
    namespace = "ru.ikom.appmetricaissue"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "ru.ikom.appmetricaissue"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            signingConfig = null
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
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}