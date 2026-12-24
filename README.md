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

The initial Android application is in the `app/` directory.

- `app/src/main/java/com/thalmu/tourmate/MainActivity.kt` — Compose screens and local beta demo flows
- `app/build.gradle.kts` — Android app module configuration
- `gradle/libs.versions.toml` — dependency versions
- `settings.gradle.kts` — Gradle project settings
- `.github/workflows/android-beta.yml` — automated Android APK build

## Beta 0.1.0

The current beta is a **single-device local preview**, not yet a complete multi-device travel service.

Included:
- Welcome and local profile flow
- Local dashboard
- Create a trip group and generate a demo invite code
- Trip details and local member preview
- Optional foreground location permission
- Read the device's last known location on request
- Stop the local sharing preview and leave a trip

Not connected yet:
- Firebase Authentication or Cloud Firestore
- Cross-device group creation and joining
- Remote member presence or location updates
- Google Maps live group map
- Continuous or background location tracking

Location stays on the phone in this preview. Do not use this beta to coordinate a real trip or rely on another person's location.

See [Beta testing guide](docs/beta-testing.md) for installation steps, test cases, and known limitations.

## Build the APK

A GitHub Actions workflow builds the debug APK on pushes to `main`, pull requests, and beta tags.

- Open the repository's **Actions** tab and select **Android beta build**.
- Download the `tourmate-beta-debug` artifact from a successful run.
- To create a GitHub prerelease, push a tag matching `v*-beta*` (for example, `v0.1.0-beta1`). The workflow attaches the APK to the prerelease.

The APK must pass the CI build before it is considered ready to install. Device testing is still required.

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
- [Beta testing guide](docs/beta-testing.md)
- [Contributing guide](CONTRIBUTING.md)

## Project Status

**Beta 0.1.0 implementation in progress.** The local Android demo flows and automated APK build workflow are committed. The first CI build and physical-device test are pending. Firebase and Google Maps integrations remain future work.

## Developer

Anmol Sapkota

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.
