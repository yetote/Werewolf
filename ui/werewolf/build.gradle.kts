plugins {
    alias(libs.plugins.ai.library)
    alias(libs.plugins.ai.ui)
    alias(libs.plugins.kotlin.android)
}
android {
    namespace = "com.ui.werewolf"
}
dependencies {
    implementation(libs.androidx.coordinatorlayout)
    implementation(libs.material)
    implementation(libs.androidx.cardview)
    implementation(libs.androidx.recyclerview)
}