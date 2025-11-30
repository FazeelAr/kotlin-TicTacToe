// In E:/workspace/MobileApps/TicTacToe/build.gradle.kts (Top-Level)

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    // It's good practice to also add parcelize here with 'apply false'
    alias(libs.plugins.kotlin.parcelize) apply false
}
