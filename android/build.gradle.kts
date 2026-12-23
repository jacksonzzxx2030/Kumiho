// The Android Gradle root. AGP 9 compiles Kotlin itself (built-in Kotlin), so
// org.jetbrains.kotlin.android must not be applied. The Kotlin Gradle plugin is
// pinned on the buildscript classpath so built-in Kotlin runs on the project
// pin instead of AGP's runtime default; the Compose compiler plugin matches it.
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.2.0")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

subprojects {
    configurations.all {
        resolutionStrategy {
            force(
                "org.jetbrains.kotlin:kotlin-stdlib:2.2.0",
                "org.jetbrains.kotlin:kotlin-stdlib-jdk7:2.2.0",
                "org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.2.0",
                "org.jetbrains.kotlin:kotlin-stdlib-common:2.2.0"
            )
        }
    }
    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
        compilerOptions {
            freeCompilerArgs.add("-Xskip-metadata-version-check")
        }
    }
}
