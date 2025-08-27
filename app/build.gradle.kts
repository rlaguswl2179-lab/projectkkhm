plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.projectkkhm"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.projectkkhm"
        minSdk = 24
        targetSdk = 34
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

    // ← 한 블록에 합치기!
    buildFeatures {
        viewBinding = true
        compose = true
    }
}

// ❌ 모듈 레벨 repositories 블록은 지움
// repositories { ... }

dependencies {
    // ---- Compose BOM (한 번 선언하고 3곳에 적용) ----
    val composeBom = platform("androidx.compose:compose-bom:2024.06.00")
    implementation(composeBom)
    androidTestImplementation(composeBom)
    debugImplementation(composeBom)

    // ---- MQTT ----
    implementation("com.github.hannesa2:paho.mqtt.android:3.6.4")
    implementation("org.eclipse.paho:org.eclipse.paho.client.mqttv3:1.2.5")

    // ---- AndroidX 기본 ----
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")

    // ---- Compose (버전 명시 X: BOM이 버전 관리) ----
    implementation("androidx.activity:activity-compose:1.9.0") // 이건 BOM 밖이라 버전 필요
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // ---- Navigation ----
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    // ---- Material & RecyclerView ----
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.recyclerview:recyclerview:1.3.1")

    // ---- LocalBroadcastManager ----
    implementation("androidx.localbroadcastmanager:localbroadcastmanager:1.1.0")

    // ---- 테스트 ----
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")

    // ---- 디버그 전용 ----
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}