# TourMate Initial Data Model

This is a logical model for the MVP. Exact Firestore paths and indexes should be finalised during implementation.

## User

| Field | Purpose |
| --- | --- |
| userId | Firebase Authentication UID |
| displayName | Name shown to other group members |
| email | Account email, where available |
| createdAt | Account creation timestamp |

Do not store passwords in the application database; authentication is delegated to Firebase Authentication.

## Group

| Field | Purpose |
| --- | --- |
| groupId | Unique group identifier |
| name | User-visible group name |
| ownerId | UID of the group owner |
| inviteCodeHash | Protected representation of an invite code |
| createdAt | Group creation timestamp |
| updatedAt | Last group metadata update |

Invite codes should be sufficiently unpredictable, rate-limited, and revocable. Avoid exposing raw invite codes in public reads.

## Membership

| Field | Purpose |
| --- | --- |
| groupId | Parent group |
| userId | Member UID |
| role | Owner or member |
| joinedAt | Membership creation time |
| sharingEnabled | Whether the member has opted in to sharing |

A user must be an active member before reading group-only data.

## Location update

| Field | Purpose |
| --- | --- |
| groupId | Group context for the update |
| userId | Member who submitted the update |
| latitude | Latitude in decimal degrees |
| longitude | Longitude in decimal degrees |
| accuracyMeters | Reported horizontal accuracy, when available |
| updatedAt | Server timestamp for freshness checks |

Location records are sensitive. Access should be limited to current group members and retention should be minimised.

## Relationships

- One user can belong to multiple groups.
- One group has one owner and multiple members.
- A location update belongs to one user within one group.
- A member's sharing state controls whether new location updates are accepted and displayed.

## Validation

- Latitude must be between -90 and 90.
- Longitude must be between -180 and 180.
- A location update must be associated with the authenticated UID, not a client-supplied arbitrary user ID.
- Timestamps should be generated or validated using trusted server-side time where possible.
- A removed member must not retain access through stale client state.
