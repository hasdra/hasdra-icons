plugins {
    alias(libs.plugins.android.library)
    id("maven-publish")
}

android {
    namespace = "app.hasdra.icons"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 29

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }

}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    api(libs.androidx.ui.graphics)
}

publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = "com.github.hasdra"
            artifactId = "hasdra-icons"
            version = "1.0.2"

            afterEvaluate {
                from(components["release"])
            }
        }
    }
}