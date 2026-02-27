plugins {
    alias(libs.plugins.ai.library)
}

android {
    namespace = "com.core.datastore"
}

dependencies {
    implementation(libs.androidx.datastore)
}