import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.LibraryExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.jetbrains.kotlin.kapt)
}

val isRunFFmpeg = providers.gradleProperty("isRunFFmpeg").map(String::toBoolean).getOrElse(false)
apply(plugin = if (isRunFFmpeg) "com.android.application" else "com.android.library")

(extensions.getByName("android") as CommonExtension<*, *, *, *, *, *>).apply {
    namespace = "com.maunc.toolbox.ffmpeg"
    compileSdk = libs.versions.compileSdkVerison.get().toInt()
    defaultConfig {
        minSdk = libs.versions.minSdkVersion.get().toInt()
        buildConfigField("boolean", "STANDALONE", isRunFFmpeg.toString())
    }
    sourceSets.getByName("main") {
        manifest.srcFile(if (isRunFFmpeg) "src/main/manifest/AndroidManifest.xml" else "src/main/AndroidManifest.xml")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

if (isRunFFmpeg) {
    extensions.configure<ApplicationExtension> {
        buildFeatures {
            dataBinding = true
            buildConfig = true
        }
        defaultConfig {
            applicationId = "com.maunc.toolbox.ffmpeg.standalone"
            targetSdk = libs.versions.targetSdkVersion.get().toInt()
            ndk { abiFilters += "arm64-v8a" }
            versionCode = providers.gradleProperty("versionCode").get().toInt()
            versionName = providers.gradleProperty("versionName").get()
        }
    }
} else {
    extensions.configure<LibraryExtension> {
        buildFeatures {
            dataBinding = true
            buildConfig = true
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    kotlinOptions.jvmTarget = "1.8"
}
kapt {
    arguments {
        arg("AROUTER_MODULE_NAME", project.name)
    }
}

dependencies {
    add("implementation", project(":library_common_base"))
    add("implementation", project(":library_custom_view"))
    add("implementation", project(":library_router"))
    add("implementation", project(":library_ffmpeg"))
    add("implementation", project(":library_video_player"))
    add("implementation", libs.ext.picture.selector)
    add("implementation", libs.arouter.api)
    if (isRunFFmpeg) add("implementation", libs.ext.auto.size)
    add("kapt", libs.arouter.compiler)
}
