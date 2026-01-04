plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.ksp)
}

dependencies {
    ksp(libs.ksp.autoServiceProcessor)
    implementation(libs.ksp.autoCommon)
    implementation(projects.vmRuntime)
    implementation(libs.square.kotlinPoet)
    implementation(libs.square.kotlinPoetKsp)
    implementation(libs.ksp.api)
    implementation(libs.ksp.autoServiceAnnotation)
    implementation(libs.metroRuntime)
}