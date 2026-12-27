# TourMate Firebase Structure

This document describes the first Firebase data layer currently in the repository. It is intentionally narrower than the planned group-travel schema.

## Enabled services

- Firebase Authentication with email and password.
- Cloud Firestore for a private user profile document.

The Android app must include its own Firebase configuration file at `app/google-services.json`. That file is ignored by Git and must be obtained from the Firebase project settings.

## Implemented collection

```
users/{userId}
```

The document ID is the authenticated Firebase UID.

| Field | Type | Purpose |
| --- | --- | --- |
| `uid` | string | Firebase Authentication UID |
| `name` | string | Display name entered at registration |
| `email` | string | Authenticated email address |
| `createdAt` | timestamp | Firestore server timestamp |

The Android `AuthRepository` creates this document after successful account creation, reads the saved display name, signs users in, and signs users out.

## Security rules

The repository includes `firestore.rules` as a starting policy. It permits a signed-in user to read and create only their own profile document. Profile updates and deletes are denied until dedicated flows are implemented.

Rules for trips, groups, memberships, and location documents are not yet enabled. Firestore denies access to paths not explicitly permitted by the rules.

Deploy and test rules in the Firebase console or with the Firebase CLI before relying on the backend. Do not use permissive test-mode rules.

## Planned group data model

The following paths remain design targets, not active client functionality:

```
groups/{groupId}
groups/{groupId}/members/{userId}
groups/{groupId}/locations/{userId}
```

Before implementing them, define membership validation, invite-code handling, location consent, retention, and access revocation. Client-side checks alone are not sufficient.
