# TourMate Architecture

## Planned stack

- Android application: Kotlin
- UI: Jetpack Compose
- Build system: Gradle with Kotlin DSL
- Authentication and data: Firebase Authentication and Cloud Firestore
- Maps: Google Maps SDK for Android
- Location: Android location APIs through a dedicated location component

This document records the intended architecture. It does not claim that the Android application or Firebase integration has already been implemented.

## High-level layers

### Presentation

Compose screens and UI state holders are responsible for rendering screens and forwarding user actions. UI components should not access Firebase or Android location APIs directly.

### Domain

Use cases describe application actions such as creating a group, joining a group, observing group members, starting sharing, and stopping sharing. Domain models should avoid depending on Firebase SDK types.

### Data

Repository interfaces are implemented by Firebase-backed data sources. Repositories map provider data into domain models and expose clear success/error states.

### Platform integrations

- Authentication provider manages sign-in sessions.
- Firestore stores group and location records subject to security rules.
- Location provider obtains device coordinates only after permission and user intent.
- Maps UI renders authorised member positions.

## Suggested package structure

```
app/src/main/java/com/tourmate/
  data/
    auth/
    groups/
    locations/
  domain/
    model/
    repository/
    usecase/
  platform/
    location/
  ui/
    auth/
    home/
    group/
    map/
    components/
```

The package name is a proposed starting point and should be confirmed when the Android project is generated.

## Data flow

1. A user action reaches a ViewModel or state holder.
2. The state holder invokes a domain use case.
3. A repository performs the required data operation.
4. The result is mapped to a domain result.
5. UI state is updated and Compose renders the new state.

## Engineering boundaries

- Keep secrets and API keys out of source control.
- Keep Firestore access behind repository interfaces.
- Treat location permission and sharing state as separate concepts.
- Make asynchronous operations observable through loading, success, and error states.
- Do not make the UI assume a write succeeded before the backend confirms it.
