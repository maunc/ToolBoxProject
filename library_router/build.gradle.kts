plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrains.kotlin.android)
}
android {
    namespace = "com.maunc.router"
    compileSdk = libs.versions.compileSdkVerison.get().toInt()
    defaultConfig { minSdk = libs.versions.minSdkVersion.get().toInt() }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {

}
