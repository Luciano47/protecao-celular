plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.luciano.protecaocelular"
    compileSdk = 34
    defaultConfig { applicationId = "com.luciano.protecaocelular"; minSdk = 24; targetSdk = 34; versionCode = 1; versionName = "1.0" }
}
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
