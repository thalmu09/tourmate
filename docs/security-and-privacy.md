# TourMate Security and Privacy Requirements

Location data can reveal a person's movements and routines. Treat it as sensitive information throughout the application.

## Authentication

- Require an authenticated Firebase user for protected operations.
- Use the authentication UID as the identity source.
- Never trust a user ID supplied by the client as proof of identity.
- Handle expired sessions and sign-out cleanly.

## Authorisation

- Only current group members may read that group's member list and location data.
- A user may update only their own profile and location records.
- Only the group owner may perform owner-only operations such as deleting the group.
- A user must not add themselves to a group by writing directly to a membership document.
- Membership removal must immediately remove access, including through direct database requests.

## Location consent

- Sharing is off by default.
- Starting and stopping sharing must be explicit.
- Android permission must be requested in context.
- The app must not continue collecting location after sharing is stopped.
- Explain what group members can see before the user opts in.

## Secrets and configuration

- Do not commit service-account keys, private credentials, signing keys, or local secret files.
- Treat map API keys as restricted credentials: apply Android application and API restrictions.
- Use local configuration or CI secrets for environment-specific values.
- Do not put privileged Firebase credentials in the Android client.

## Firestore rules

Security rules must validate authentication, group membership, ownership, and the relationship between the authenticated user and the target record. Rules should default to deny. Never deploy permissive test rules to production.

## Data minimisation

- Collect only fields needed for the MVP.
- Avoid collecting location when sharing is disabled.
- Establish a retention and deletion policy.
- Do not expose location data in logs, analytics, crash reports, or public repository examples.

## Release checklist

Before a public release, review Firebase rules, API key restrictions, data deletion behaviour, permission rationale, dependency updates, and the privacy notice. Test access with multiple accounts, including non-members and removed members.
