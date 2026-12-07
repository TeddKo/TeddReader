plugins { id("teddreader.feature.impl") }

kotlin {
    sourceSets {
        iosMain.dependencies {
            implementation(libs.hig.components)
        }
        commonMain.dependencies {
            implementation(libs.coil.compose)
            implementation(libs.coil.svg)
        }
    }
}
