# Android Template

A Kotlin and Jetpack Compose starter for Android 15 and newer. The demo has a task list and an About screen. Try adding a task, marking it complete and navigating back.

## Getting started

1. Use Android Studio with its bundled JetBrains Runtime 25 and the Android SDK. The project compiles against API 37.1, targets API 37 and uses Build Tools 36.0.0. Install the required SDK packages in SDK Manager before building.
2. Open the repository root in Android Studio and sync Gradle. For command-line builds, review `mise.toml` and run `mise trust ./mise.toml` if prompted.
3. Run `mise run check`. Select an API 35 or newer device and run the `app` configuration in Android Studio.

The Windows defaults use the standard Android Studio and SDK locations and Command-line Tools 24.0. On Linux and macOS, set `JAVA_HOME` to JBR 25 and `ANDROID_HOME` to the SDK before starting mise. The wrapper downloads Gradle and project dependencies. Automatic JDK, SDK and mise tool installation is disabled for local builds.

## Commands

| Command | Action |
| --- | --- |
| `mise run fmt` | Format Kotlin and Gradle Kotlin scripts with Spotless and ktfmt. |
| `mise run lint` | Check formatting and run Android Lint. |
| `mise run test` | Run the ViewModel tests on the JVM. |
| `mise run build` | Build `app/build/outputs/apk/debug/app-debug.apk`. |
| `mise run check` | Check formatting, run Lint and JVM tests, and build the debug APK. |
| `mise run test-device` | Run the Compose tests on connected devices or emulators. |

GitHub Actions runs checks, builds debug and unsigned release APKs, and runs the UI suite on an API 35 emulator.

## How the demo fits together

- [App.kt](app/src/main/java/com/example/template/App.kt) owns the Navigation 3 back stack and collects the task list with lifecycle awareness.
- [TodosViewModel.kt](app/src/main/java/com/example/template/viewmodel/TodosViewModel.kt) exposes a read-only StateFlow. The list survives activity recreation and resets when the process ends.
- [Screens](app/src/main/java/com/example/template/ui/screens) use Material 3 and [Lucide icons](https://github.com/composablehorizons/compose-icons). The draft belongs to the input field.
- [Unit tests](app/src/test/java/com/example/template/viewmodel/TodosViewModelTest.kt) cover the task operations. [Device tests](app/src/androidTest/java/com/example/template/AppTest.kt) cover user interactions, back navigation and activity recreation.

## Starting a new app

1. Change `rootProject.name` in `settings.gradle.kts` and `app_name` in `app/src/main/res/values/strings.xml`.
2. Refactor `com.example.template` across `main`, `test` and `androidTest` in Android Studio. Update `namespace` and `applicationId` in `app/build.gradle.kts`.
3. Replace the sample routes, screens, ViewModel, launcher artwork and tests. Keep the shared theme, build configuration and version catalog as needed.
4. Run `mise run check` and `mise run test-device` before your first commit.
