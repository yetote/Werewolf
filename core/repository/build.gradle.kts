plugins {
    alias(libs.plugins.ai.library)
}

android {
    namespace = "com.core.repository"
}

dependencies {
    implementation(project(":core:network"))
    implementation(project(":core:datastore"))
    implementation (libs.ktor.client.core)
    implementation (libs.ktor.client.android)
    implementation (libs.ktor.negotiation)
    implementation (libs.ktor.serialization.json)
    implementation (libs.ktor.log)
}