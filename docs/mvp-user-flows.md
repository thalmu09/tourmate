# TourMate MVP User Flows

## 1. Registration and sign-in

1. The user opens TourMate.
2. The user chooses registration or sign-in.
3. The app validates the form and submits credentials to the authentication provider.
4. On success, the app opens the authenticated home screen.
5. On failure, the app shows a useful error without exposing provider internals.

## 2. Create a group

1. An authenticated user selects **Create group**.
2. The user enters a group name.
3. The app creates a group and records the creator as its owner/member.
4. The app displays the group's join code or invite mechanism.
5. The owner can open the group screen.

The group must not be created if the request fails. The UI should not display a success state until the backend confirms creation.

## 3. Join a group

1. The user selects **Join group**.
2. The user enters a valid invite code.
3. The backend verifies the code and membership rules.
4. The app adds the user as a member and opens the group.
5. Invalid, expired, or revoked codes produce a clear error.

## 4. Start location sharing

1. A member opens a group and selects **Share my location**.
2. The app explains why location access is needed.
3. The app requests the appropriate Android location permission.
4. If permission is granted, the app obtains a location fix.
5. The app publishes an update associated with the signed-in user and group.
6. The UI indicates that sharing is active.

If permission is denied, the app must explain how the user can continue without sharing. It must not silently enable tracking.

## 5. View group locations

1. A member opens the group map.
2. The app loads only locations visible to current group members.
3. Each sharing member is represented on the map.
4. A member's detail shows their display name and last update time.
5. Missing or old updates are labelled as unavailable or stale rather than presented as live.

## 6. Stop sharing

1. The member selects **Stop sharing**.
2. The app stops further location updates.
3. The app updates the member's sharing state.
4. The UI confirms sharing is off.

Stopping sharing must work even if the user remains a member of the group.

## 7. Leave or delete a group

- A member can leave a group after confirmation.
- Only an authorised owner can delete a group.
- Deletion requires confirmation and must revoke member access.
- The app should handle a group that has already been deleted or a membership that has changed elsewhere.

## Common states to design

Loading, empty group, invalid invite, permission denied, location unavailable, offline, stale location, expired session, and backend error.
