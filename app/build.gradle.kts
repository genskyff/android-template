plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
}

val appId = providers.gradleProperty("app.id").get()
val releaseVersion = providers.gradleProperty("app.version").get()

require(
    releaseVersion.matches(Regex("""(0|[1-9][0-9]{0,2})(\.(0|[1-9][0-9]{0,2})){2}""")) &&
        releaseVersion != "0.0.0",
) {
    "app.version must be a nonzero major.minor.patch version with each part in 0..999"
}

val revision =
    if (rootProject.file(".git").exists()) {
        val head = providers.exec {
            commandLine("git", "rev-parse", "--verify", "--quiet", "HEAD")
            isIgnoreExitValue = true
        }
        val result = head.result.get()
        if (result.exitValue == 1) ""
        else {
            result.assertNormalExitValue()
            "+${head.standardOutput.asText.get().take(7)}"
        }
    } else ""

android {
    namespace = appId
    buildFeatures.buildConfig = true
    compileSdk {
        version =
            release(37) {
                minorApiLevel = 1
            }
    }

    defaultConfig {
        applicationId = appId
        minSdk = 35
        targetSdk = 37
        versionCode = releaseVersion.split('.').fold(0) { code, part -> code * 1000 + part.toInt() }
        versionName = releaseVersion

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            buildConfigField("String", "DISPLAY_VERSION", "\"$releaseVersion-dev$revision\"")
        }
        release {
            buildConfigField("String", "DISPLAY_VERSION", "\"$releaseVersion$revision\"")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.kotlinx.serialization.core)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.lucide)

    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
