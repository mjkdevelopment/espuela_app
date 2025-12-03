import org.gradle.api.JavaVersion

plugins {
    id("com.android.application")
    id("kotlin-android")
    // El plugin de Flutter debe ir después de Android y Kotlin
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    // 👇 pon aquí tu namespace; puede ser igual al applicationId
    namespace = "com.example.spoila_notifier"

    // Estas 2 líneas las maneja Flutter
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        // 👇 si quieres luego cambiamos esto por algo más bonito
        applicationId = "com.example.spoila_notifier"

        // Dejamos que Flutter decida el minSdk por ahora
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion

        // Estos usan valores que Flutter pone en local.properties
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // Para poder hacer flutter run --release sin firmar todavía
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    // Ruta al proyecto Flutter
    source = "../.."
}
