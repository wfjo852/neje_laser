import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// 빌드할 때마다 날짜·시간으로 버전을 올린다 (디버그/릴리스 공통, 한국 시간 기준)
val buildTime: LocalDateTime = LocalDateTime.now(ZoneId.of("Asia/Seoul"))
// versionCode 한도(2,100,000,000) 때문에 yyMMddHHmm 그대로는 못 쓰고, 2024-01-01부터 흐른 분 수를 쓴다
val buildVersionCode = ChronoUnit.MINUTES.between(LocalDateTime.of(2024, 1, 1, 0, 0), buildTime).toInt()
val buildVersionName: String = buildTime.format(DateTimeFormatter.ofPattern("yyyy.MM.dd.HHmm"))

android {
    namespace = "com.nejestudio"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.nejestudio"
        minSdk = 26
        targetSdk = 35
        versionCode = buildVersionCode
        versionName = buildVersionName
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }

    // APK 파일명에 버전 표시: NejeStudio-2026.11.29.1405-debug.apk
    applicationVariants.all {
        val variant = this
        outputs.all {
            (this as com.android.build.gradle.internal.api.BaseVariantOutputImpl).outputFileName =
                "NejeStudio-${variant.versionName}-${variant.buildType.name}.apk"
        }
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.exifinterface:exifinterface:1.3.7")

    testImplementation("junit:junit:4.13.2")
}
