plugins {
    alias(libs.plugins.android.library)
    id("template.android")
}

android { namespace = "${providers.gradleProperty("app.id").get()}.ui" }

dependencies {
    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.runtime)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
}
