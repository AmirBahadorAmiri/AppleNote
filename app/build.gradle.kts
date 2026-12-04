plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "ir.amirbahadoramiri.applenotebook"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "ir.amirbahadoramiri.applenotebook"
        minSdk = 26
        targetSdk = 37
        versionCode = 9
        versionName = "1.2.3"
        multiDexEnabled = true

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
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

    implementation(libs.rxandroid)
    implementation(libs.rxjava)

    implementation(libs.room.runtime)
    annotationProcessor(libs.room.compiler)
    implementation(libs.room.rxjava3)

    implementation(libs.telegramdialog)

}