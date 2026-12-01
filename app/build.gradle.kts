plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
    id("org.jetbrains.kotlin.serialization")
    id("kotlinx-serialization")
}

android {
    namespace = "com.mobilestudio"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.mobilestudio"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }
    buildTypes {
        release { isMinifyEnabled = true; shrinkResources = true; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"); signingConfig = signingConfigs.getByName("release") }
        debug { isMinifyEnabled = false; isDebuggable = true; applicationIdSuffix = ".debug"; versionNameSuffix = "-debug" }
    }
    signingConfigs { create("release") { storeFile = file(System.getenv("KEYSTORE_PATH") ?: ""); storePassword = System.getenv("KEYSTORE_PASSWORD"); keyAlias = System.getenv("KEY_ALIAS"); keyPassword = System.getenv("KEY_PASSWORD") } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17"; freeCompilerArgs += listOf("-Xopt-in=kotlin.RequiresOptIn","-Xopt-in=kotlinx.coroutines.ExperimentalCoroutinesApi","-Xopt-in=androidx.compose.material3.ExperimentalMaterial3Api","-Xopt-in=androidx.compose.foundation.ExperimentalFoundationApi","-Xopt-in=androidx.compose.animation.ExperimentalAnimationApi","-Xopt-in=androidx.lifecycle.ExperimentalLifecycleApi") }
    buildFeatures { compose = true; viewBinding = true; dataBinding = true }
    composeOptions { kotlinCompilerExtensionVersion = "1.5.11" }
    packagingOptions { resources { excludes += "/META-INF/{AL2.0,LGPL2.1,LICENSE,LICENSE.txt,license.txt,NOTICE,NOTICE.txt}" }; jniLibs { useLegacyPackaging = true } }
}

dependencies {
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.biometric.ktx)
    implementation(libs.androidx.window)
    implementation(libs.androidx.window.java)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
    implementation(platform(libs.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3.window.size)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.compose.animation)
    implementation(libs.androidx.compose.animation.graphics)
    implementation(libs.androidx.compose.runtime.livedata)
    implementation(libs.androidx.compose.runtime.rxjava3)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.play.services)
    testImplementation(libs.kotlinx.coroutines.test)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.serialization.protobuf)
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.androidx.viewmodel)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.moshi)
    implementation(libs.retrofit.converter.scalars)
    implementation(libs.moshi.kotlin)
    implementation(libs.moshi.adapters)
    ksp(libs.moshi.codegen)
    implementation(libs.filament.android)
    implementation(libs.filament.utils)
    implementation(libs.filament.gltfio)
    implementation(libs.filament.matdbg)
    implementation(libs.markwon.core)
    implementation(libs.markwon.strikethrough)
    implementation(libs.markwon.tasklist)
    implementation(libs.markwon.tables)
    implementation(libs.markwon.html)
    implementation(libs.markwon.image.coil)
    implementation(libs.guava)
    implementation(libs.commons.io)
    implementation(libs.commons.compress)
    testImplementation(libs.junit)
    testImplementation(libs.mockito.core)
    testImplementation(libs.mockk)
    androidTestImplementation(libs.androidx.test.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

ksp { arg("room.schemaLocation", "$projectDir/schemas"); arg("moshi.serialization", "true") }
tasks.withType(org.jetbrains.kotlin.gradle.tasks.KotlinCompile).configureEach { kotlinOptions { freeCompilerArgs += listOf("-Xopt-in=kotlin.RequiresOptIn","-Xopt-in=kotlinx.coroutines.ExperimentalCoroutinesApi","-Xopt-in=androidx.compose.material3.ExperimentalMaterial3Api","-Xopt-in=androidx.compose.foundation.ExperimentalFoundationApi","-Xopt-in=androidx.compose.animation.ExperimentalAnimationApi","-Xopt-in=androidx.lifecycle.ExperimentalLifecycleApi") } }