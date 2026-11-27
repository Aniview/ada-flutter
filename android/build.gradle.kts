group = "com.adservrs.ada.flutter"
version = "1.0-SNAPSHOT"

plugins {
    id("com.android.library")
}

// AGP 9+ provides built-in Kotlin plugin unless the host app opts out with android.builtInKotlin=false,
// and applying kotlin-android on top of built-in Kotlin fails the build.
val isBuiltInKotlinEnabled = androidComponents.pluginVersion.major >= 9 &&
    providers.gradleProperty("android.builtInKotlin").orNull?.toBoolean() != false

if (!isBuiltInKotlinEnabled) {
    apply(plugin = "org.jetbrains.kotlin.android")
}

android {
    namespace = "com.adservrs.ada.flutter"

    compileSdk = 36

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        minSdk = 24
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            all {
                it.useJUnitPlatform()

                it.outputs.upToDateWhen { false }

                it.testLogging {
                    events("passed", "skipped", "failed", "standardOut", "standardError")
                    showStandardStreams = true
                }
            }
        }
    }
}

// same problem as with Kotlin plugin if we want to support AGP8 and AGP9
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("com.adservrs:ada:1.8.0")
}
