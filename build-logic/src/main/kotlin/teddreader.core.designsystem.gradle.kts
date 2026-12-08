import org.gradle.api.artifacts.VersionCatalogsExtension

plugins {
    id("teddreader.kmp.compose")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

kotlin {
    sourceSets {
        iosMain.dependencies {
            // iOS 전용 HIG 컴포넌트이며 Android 런타임 클래스패스에는 포함하지 않는다.
            implementation(libs.findLibrary("hig-components").get())
        }
        commonMain.dependencies {
            implementation(project(":core:common"))
        }
    }
}
