// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    //para que funcione
    alias(libs.plugins.kotlin.android) apply false

    //id("org.google.devtools.ksp") version "1.9.0-1.0.13" apply false
    id("org.google.devtools.ksp") version "1.9.24-1.0.20" apply false
    //id("org.google.devtools.ksp") version "2.0.21-1.0.27" apply false
}