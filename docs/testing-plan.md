# TourMate MVP Testing Plan

## Authentication

- Register with valid details.
- Reject invalid input and show useful errors.
- Sign in and sign out.
- Restore a valid session after app restart.
- Handle expired or revoked sessions.

## Group management

- Create a group with a valid name.
- Reject empty or invalid group names.
- Join with a valid invite code.
- Reject invalid, expired, and revoked codes.
- Prevent duplicate or unauthorised membership.
- Verify that only the owner can delete a group.
- Verify that a member can leave a group.

## Location permissions and sharing

- Start sharing after granting permission.
- Handle approximate location.
- Handle permission denial and permanent denial.
- Confirm no location update is sent while sharing is off.
- Stop sharing and confirm updates cease.
- Handle location services being disabled.
- Handle unavailable or inaccurate location fixes.

## Map and freshness

- Display current sharing members.
- Display each member's last update time.
- Mark old updates as stale.
- Handle a member with no location record.
- Handle a member who stops sharing or leaves.
- Confirm a non-member cannot access group locations.

## Connectivity and reliability

- Test offline startup and reconnection.
- Test a failed location write.
- Ensure the UI does not show an unconfirmed write as successful.
- Test process recreation and app restart.
- Test on more than one Android device and API level.

## Security tests

Use at least two separate test accounts and verify direct backend access, not only UI behaviour.

- Account A cannot read a group it has not joined.
- Account A cannot write a location for Account B.
- A removed member loses access.
- A non-owner cannot delete a group.
- A member cannot enable sharing for another member.

## Release readiness

Run unit tests, repository/data-layer tests, UI tests for core flows, and Firestore emulator rule tests before release. Record known limitations rather than treating untested features as complete.
