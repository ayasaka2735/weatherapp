plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.weatherapp"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.weatherapp"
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
    buildFeatures {
        compose = true
    }
}

dependencies {
    // --- CÁC THƯ VIỆN ĐÃ CÓ SẴN TRÊN MÁY BẠN ---
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // --- BỔ SUNG 1: THƯ VIỆN VIEWMODEL COMPOSE (BÀI 4A-3) ---
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")

    // --- BỔ SUNG 2: THƯ VIỆN RETROFIT & GIẢI MÃ JSON (BÀI 5A-2 LẤY DỮ LIỆU INTERNET) ---
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-kotlinx-serialization:2.11.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")

    // --- BỔ SUNG 3: THƯ VIỆN CƠ SỞ DỮ LIỆU ROOM CỤ CỤC BỘ (BÀI 6A-1) ---
    implementation("androidx.room:room-runtime:2.6.1")
    // Dòng này giúp Room biên dịch mã nguồn tự động
    annotationProcessor("androidx.room:room-compiler:2.6.1")

    // --- BỔ SUNG 1: THƯ VIỆN VIEWMODEL COMPOSE (BÀI 4A-3) ---
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")

    // 🔥 THÊM DÒNG NÀY VÀO ĐỂ SỬA LỖI ĐIỀU HƯỚNG MÀN HÌNH (BÀI 4B-3) 🔥
    implementation("androidx.navigation:navigation-compose:2.8.5")

    // --- CÁC THƯ VIỆN KIỂM THỬ ĐÃ CÓ CỦA MÁY ---
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}