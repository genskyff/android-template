# Android Template

A Kotlin and Jetpack Compose starter for Android 15 and later.

## Features

- Material 3, Navigation 3, ViewModel, StateFlow and Lucide icons.
- Shared UI in `modules/ui/` and Gradle conventions in `build-logic/`.
- Separate debug and release apps, with R8 and resource shrinking for release builds.
- Dependency locking, SHA-256 verification, Spotless, Android Lint and Compose tests.

## Getting Started

Install Android Studio with JBR 25, SDK Platform 37.1, Build Tools 36.0.0 and Platform Tools. Open the project, sync Gradle and run `app` on an API 35 or newer device.

To start a new app, replace the Todo and About screens, then update the project identity.

1. Set `rootProject.name` in `settings.gradle.kts`. Set `app.id` and `app.version` in `gradle.properties`.
2. Refactor `com.example.template` in both modules and tests. Update the main and debug `app_name` resources.
3. Run `mise run fmt` and `mise run check`.

## Scripts

The [mise tasks](mise.toml) use the Gradle Wrapper. On Linux and macOS, set `JAVA_HOME` to JBR 25 and `ANDROID_HOME` to the SDK.

| Command | Description |
| --- | --- |
| `mise run build` | Build the debug APK |
| `mise run test` | Run unit tests |
| `mise run test-device` | Run UI tests on connected devices. Set `ANDROID_SERIAL` to select one |
| `mise run lint` | Check formatting and run Android Lint |
| `mise run fmt` | Format Kotlin and Gradle scripts |
| `mise run check` | Run local checks and build the debug APK |
| `mise run deps-lock` | Refresh dependency locks and checksums after dependency changes |
| `mise run deps-clean` | Remove unused versions from the checksum file after a strict build in a temporary copy (requires Git) |

## GitHub Releases (optional)

Use an app ID outside `com.example`. Restrict the `release` environment to tags matching `[0-9]*.[0-9]*.[0-9]*`.

- Secrets `ANDROID_KEYSTORE_BASE64` and `ANDROID_KEYSTORE_PASSWORD` hold the Base64-encoded PKCS12 file and its password. Use alias `release` and the same password for the store and key.
- Variable `ANDROID_CERT_SHA256` holds the signing certificate fingerprint as 64 hex digits.

After CI passes on the default branch, push a tag matching `app.version`, such as `1.0.0`. The [release workflow](.github/workflows/release.yaml) publishes the signed APK and its SHA-256 checksum.
