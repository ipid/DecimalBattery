val APP_VERSION_NAME = "1.0.3"
val APP_NAME = "Decimal.Battery"
val APP_PACKAGE_NAME = "me.ipid.android.decimalbattery"

plugins {
    id("com.android.application")
    id("kotlin-parcelize")
}

android {
    namespace = APP_PACKAGE_NAME
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    defaultConfig {
        applicationId = APP_PACKAGE_NAME
        minSdk = 23
        targetSdk = 33
        versionCode = 1000003
        versionName = APP_VERSION_NAME

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        viewBinding = true
    }
}
base {
    archivesName = "${APP_NAME}-v${APP_VERSION_NAME}-${APP_PACKAGE_NAME}"
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.3.0")
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
}
