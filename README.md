# TourMate

TourMate is an Android group travel companion designed to help friends stay connected and coordinate during trips.

The first release focuses on a small, privacy-conscious MVP: users can create or join a travel group, choose when to share their location, and view participating members on a group map.

## Planned MVP Features

- User registration and authentication
- Create and join travel groups
- Invite members using a group join mechanism
- Opt-in location sharing
- Interactive group map with member locations
- Last-updated timestamps so stale locations are clear
- Controls to stop sharing or leave a group

Features such as meeting points and emergency SOS alerts may be considered after the core experience is working reliably.

## Technology Stack

- Kotlin
- Android Studio
- Jetpack Compose
- Firebase (planned)
- Google Maps SDK (planned)

## Project Structure

The initial Android application scaffold is in the `app/` directory.

- `app/src/main/java/com/thalmu/tourmate/MainActivity.kt` — initial Jetpack Compose welcome screen
- `app/build.gradle.kts` — Android app module configuration
- `gradle/libs.versions.toml` — dependency versions
- `settings.gradle.kts` — Gradle project settings

## Getting Started

1. Install Android Studio and its Android SDK.
2. Open this repository as an existing project in Android Studio.
3. Allow Gradle to sync and download the required dependencies.
4. Connect an Android phone with USB debugging enabled, or configure an emulator.
5. Run the `app` configuration.

The project scaffold has not yet been built or tested on a device. The Gradle wrapper files will be added/verified as part of the local Android Studio setup.

## Project Documentation

- [Product scope](docs/product-scope.md)
- [Architecture](docs/architecture.md)
- [MVP user flows](docs/mvp-user-flows.md)
- [Data model](docs/data-model.md)
- [Firebase structure](docs/firebase-structure.md)
- [Location sharing](docs/location-sharing.md)
- [Security and privacy](docs/security-and-privacy.md)
- [Development setup](docs/development-setup.md)
- [Testing plan](docs/testing-plan.md)
- [Contributing guide](CONTRIBUTING.md)

## Project Status

**Android scaffold started.** The repository now contains the initial Gradle project configuration, Android manifest, and a Jetpack Compose welcome screen. Build verification and device testing are still pending.

## Developer

Anmol Sapkota

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.
