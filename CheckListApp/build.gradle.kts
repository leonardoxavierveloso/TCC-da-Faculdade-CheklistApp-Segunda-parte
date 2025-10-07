// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.jetbrainsKotlinAndroid) apply false
}
buildscript {
    dependencies {
        // Mude de 8.3.1 para 8.9.1 ou superior
        classpath("com.android.tools.build:gradle:8.3.1")
        // Se estiver usando Kotlin, atualize também:
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.0")
    }
}