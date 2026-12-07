import org.gradle.api.artifacts.VersionCatalogsExtension

plugins {
    id("teddreader.koin")
    id("teddreader.kmp.compose")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
val featurePath = project.path.removeSuffix(":impl")

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(project("$featurePath:api"))
            implementation(project(":core:common"))
            implementation(project(":core:domain"))
            implementation(project(":core:designsystem"))
            implementation(project(":core:ui"))
            implementation(libs.findLibrary("jetbrains-navigation3-ui").get())
            implementation(libs.findLibrary("kotlinx-serialization-core").get())
            implementation(libs.findLibrary("koin-core").get())
            implementation(libs.findLibrary("koin-compose").get())
            implementation(libs.findLibrary("koin-compose-viewmodel").get())
            implementation(libs.findLibrary("koin-compose-navigation3").get())
        }
    }
}
