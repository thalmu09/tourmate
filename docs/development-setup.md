# Local Development Setup

## Required tools

- A supported JDK version for the selected Android Gradle Plugin.
- Android Studio with Android SDK and platform tools.
- Kotlin and Gradle versions selected through the Android project configuration.
- An Android emulator or a physical Android device.
- A Firebase project for authentication and database integration.
- A Google Maps API key restricted to the Android application.

Install Android Studio and SDK components using the official Android developer documentation. Do not assume that a system-wide Gradle installation is required; prefer the Gradle wrapper generated with the project.

## First project setup

1. Clone the repository.
2. Open the Android project root in Android Studio.
3. Allow Gradle sync to complete.
4. Install the SDK platform and build tools requested by the project.
5. Configure Firebase using the project's documented local setup.
6. Add restricted map configuration without committing private credentials.
7. Run the app on an emulator or connected device.

## Configuration safety

- Keep local-only configuration out of Git.
- Never commit service-account JSON, signing credentials, or private keys.
- Do not paste production secrets into issues, screenshots, or logs.
- Document required configuration keys using placeholder names only.

## Current repository status

The repository currently contains project documentation and the initial repository metadata. The Android application scaffold, Gradle wrapper, Firebase integration, and map screen still need to be created and verified.

## Before opening a pull request

Run the available build and tests, inspect the diff, remove local secrets, and update documentation when setup steps or architecture decisions change.
