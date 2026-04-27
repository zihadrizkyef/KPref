plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.zenwel.kpref"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 21

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.gson)

    androidTestImplementation(libs.androidx.runner)
    androidTestImplementation(libs.androidx.junit)
}