plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.metro)
}

kotlin {
    jvm()
    sourceSets {
        commonMain.dependencies {
        }
    }
}