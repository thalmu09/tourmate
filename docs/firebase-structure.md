# TourMate Firebase Planning Notes

This document proposes a Firestore layout for the MVP. It is a design reference, not deployable security rules.

## Proposed collections

```
users/{userId}
groups/{groupId}
groups/{groupId}/members/{userId}
groups/{groupId}/locations/{userId}
```

### users/{userId}

Contains the minimum profile fields needed by the app. A user should be able to read and update only their own private profile fields unless a specific public group-facing profile projection is introduced.

### groups/{groupId}

Contains group metadata, owner UID, and timestamps. Group reads require active membership. Group creation should assign the authenticated creator as owner in a trusted and validated operation.

### groups/{groupId}/members/{userId}

Represents membership and role. Membership writes must be controlled so clients cannot grant themselves access or promote themselves to owner.

### groups/{groupId}/locations/{userId}

Stores the latest location for a member who has opted in. Reads require current group membership. Writes must verify that the authenticated UID matches the location document user ID and that sharing is enabled.

## Access matrix

| Resource | Read | Create/update | Delete |
| --- | --- | --- | --- |
| Own user profile | Owner | Owner, validated fields | Owner or account workflow |
| Group metadata | Current members | Owner / validated group workflow | Owner only |
| Membership | Current members, as needed | Trusted membership workflow | Owner or self-leave workflow |
| Location | Current members | Same user while sharing is enabled | Owner/self or retention workflow |

This matrix must be translated into and tested against actual Firestore Security Rules. Client-side checks are not security boundaries.

## Operational notes

- Use server timestamps for authoritative update times.
- Add indexes only after the real query patterns are implemented.
- Consider a callable backend operation for invite-code validation and membership creation.
- Ensure group deletion cleans up subcollections; Firestore does not automatically delete nested collections.
- Never commit Firebase service-account credentials or production secrets.
