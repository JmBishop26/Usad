This is a Kotlin Multiplatform project targeting Android, iOS.

* [/iosApp](./iosApp/iosApp) contains an iOS application. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`

### Scheduled maintenance reminders (Android)

The app schedules a daily background check at **8:00 AM** for maintenance items that are:

- around **85% progress**,
- **due**, or
- **overdue**.

If notifications are enabled in Settings, tapping a reminder notification opens the app directly to
that maintenance's details page.
Reminders are scheduled as persistent daily background work around **8:00 AM** and continue across
app restarts.

### Appearance

The app supports **System**, **Light**, and **Dark** appearance modes from **Settings >
Preferences > Theme**.
Theme preference is persisted and applied across app restarts.

### GPS trip tracking in background (Android)

When a GPS trip is started, the app promotes tracking to an Android foreground service with an
ongoing notification.
This keeps trip tracking active while the app is in background or the screen is off, until the trip
is ended.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…