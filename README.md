# VELORA — Personal Productivity

A native Android task manager built with Kotlin and Jetpack Compose (Material 3). Create, complete, delete and filter tasks, track completion progress, and retain tasks locally across restarts. No account, network or credentials required.

## Getting started

Install JDK 17, Android SDK 35 and Gradle 8.9. Open this directory in Android Studio, configure the local SDK and sync with Gradle 8.9. Run the app on an API 24+ emulator or device. Alternatively run `gradle assembleDebug` and install `app/build/outputs/apk/debug/app-debug.apk` with adb. No Gradle wrapper is bundled; use an installed Gradle 8.9 or generate one with `gradle wrapper --gradle-version 8.9`.

## Architecture

`Tasks.kt` contains pure immutable task operations. `TaskStore` serializes tasks as JSON in private SharedPreferences. `MainActivity` renders Compose state and saves each mutation. This small MVP uses a single screen and synchronous reads; a larger app should use a ViewModel and Room/DataStore with migrations and error recovery. No reminders, cloud sync, due dates or editing yet. Docker is not needed for the Android runtime.

## Tests

Run `gradle testDebugUnitTest`. GitHub Actions is configured to run unit tests and assemble a debug APK. Android UI and persistence integration require device testing.

## License

MIT.
