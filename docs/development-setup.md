# Local Development Setup

## Required tools

- JDK 17.
- Android Studio with Android SDK Platform 36 and platform tools.
- The Gradle wrapper included in the repository.
- An Android emulator or physical Android device.
- A Firebase project with Email/Password Authentication and Cloud Firestore enabled.

## Clone and open

1. Clone the repository.
2. Open the project root in Android Studio.
3. Allow Gradle sync to finish.
4. Install the SDK platform and build tools requested by the project.
5. Build and run the app on an emulator or connected device.

## Firebase configuration

1. Open the Firebase console and select the TourMate project.
2. Register an Android app using application ID `com.thalmu.tourmate`.
3. Download the Android `google-services.json` configuration file.
4. Place it at `app/google-services.json`.
5. Confirm Email/Password is enabled under Authentication sign-in providers.
6. Create a Cloud Firestore database.
7. Review `firestore.rules` and deploy the rules before testing profile writes.

The configuration file is intentionally excluded by `.gitignore`. Do not commit it, service-account keys, private signing keys, or production secrets.

## Build from the terminal

Use the project wrapper and JDK 17:

```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
./gradlew :app:assembleDebug
```

The debug APK is written to:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Before opening a pull request

Run the build, test on a device, inspect the diff, and check that no local configuration or credentials are staged. Update this document when the required setup changes.
