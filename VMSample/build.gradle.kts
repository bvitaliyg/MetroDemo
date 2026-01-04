plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.metro)
    alias(libs.plugins.ksp)
}

kotlin {
    jvm()
    sourceSets {
        commonMain.dependencies {
            implementation(projects.vmRuntime)
        }
    }
}

dependencies {
    ksp(projects.vmCompiler)
}