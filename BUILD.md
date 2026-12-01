# Mobile Studio - Build Instructions

## Prerequisites

- **JDK 17** or higher
- **Android SDK** with API level 34
- **Gradle 8.5** (included via wrapper)
- **Kotlin 1.9.22**

## Quick Start

```bash
git clone <repository-url>
cd mobile-studio
chmod +x gradlew
./gradlew assembleDebug
```

## Build Variants

| Variant | Description |
|---------|-------------|
| `debug` | Debug build with logging, no minification |
| `release` | Optimized, minified, signed release build |

## Output Locations

- **Debug APK**: `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK**: `app/build/outputs/apk/release/app-release.apk`
- **AAB (Play Store)**: `app/build/outputs/bundle/release/app-release.aab`

## Signing Configuration (Release)

Set environment variables:
```bash
export KEYSTORE_PATH=/path/to/keystore.jks
export KEYSTORE_PASSWORD=your_keystore_password
export KEY_ALIAS=your_key_alias
export KEY_PASSWORD=your_key_password
```

Or create `local.properties`:
```properties
keystore.path=/path/to/keystore.jks
keystore.password=your_keystore_password
key.alias=your_key_alias
key.password=your_key_password
```

## Development Commands

```bash
./gradlew lint              # Run lint checks
./gradlew test              # Run unit tests
./gradlew connectedAndroidTest  # Run instrumented tests
./gradlew dependencies      # Generate dependencies report
./gradlew clean             # Clean build
./gradlew assembleDebug --info  # Verbose build
```

## IDE Setup

**Android Studio (Recommended)**
1. Open project in Android Studio
2. Wait for Gradle sync
3. Run `app` configuration on device/emulator

**VS Code / IntelliJ**
1. Install Kotlin and Android extensions
2. Open project folder
3. Run Gradle tasks from terminal

## Troubleshooting

### Gradle Sync Fails
```bash
./gradlew clean --refresh-dependencies
```

### Out of Memory
Increase Gradle heap in `gradle.properties`:
```properties
org.gradle.jvmargs=-Xmx8192m
```

### Filament NDK Issues
Ensure NDK is installed:
```bash
sdkmanager "ndk;25.2.9519653"
```

### KSP Errors
```bash
./gradlew clean kspKotlin assembleDebug
```

## CI/CD Example (GitHub Actions)

```yaml
name: Build
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: 'temurin'
          java-version: '17'
      - uses: android-actions/setup-android@v3
      - name: Build Debug
        run: ./gradlew assembleDebug
      - name: Upload APK
        uses: actions/upload-artifact@v4
        with:
          name: app-debug
          path: app/build/outputs/apk/debug/app-debug.apk
```

## Performance Tips

1. Enable R8 full mode for smaller release builds
2. Use baseline profiles for faster startup
3. Enable Gradle configuration cache for faster builds
4. Use offline mode for repeat builds: `./gradlew assembleDebug --offline`