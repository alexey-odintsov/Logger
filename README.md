# Logger

KMP Logger for Desktop and Android apps.


## Usage

### Kotlin Multiplatform

Add the dependency to your `commonMain` source set in `build.gradle.kts`:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("io.github.alexey-odintsov:logger:0.0.1")
        }
    }
}
```

### Android

Add the dependency to your app's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("io.github.alexey-odintsov:logger-android:0.0.1")
}
```

