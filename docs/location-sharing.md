# TourMate Location Sharing Lifecycle

## Consent and permission

Android location permission is not the same as consent to share with a group. TourMate must require a clear in-app action to start sharing, even when the operating system permission was granted previously.

Request only the permission level required by the implemented feature. Explain the purpose before requesting it. Handle approximate location and permission denial gracefully.

## Start

1. Confirm the user is authenticated and is an active group member.
2. Confirm the user has explicitly enabled sharing for that group.
3. Confirm the required Android permission is available.
4. Obtain a location fix and inspect its accuracy.
5. Submit the update using the authenticated identity and trusted timestamp.
6. Display the sharing state only after the operation is accepted.

## Update policy

The MVP should use a conservative update policy that balances usefulness, battery use, and data cost. Avoid high-frequency updates when a member is stationary. The final interval and distance thresholds should be measured on real devices before being fixed.

Do not publish invalid coordinates or obviously unusable fixes. Record accuracy where available so the UI can communicate uncertainty.

## Stop

When a user stops sharing:

- Stop requesting new location updates.
- Cancel any active location callback or subscription.
- Persist the sharing-disabled state.
- Prevent subsequent writes from that member while sharing is disabled.
- Update the UI to show that sharing has stopped.

The backend must enforce the sharing state; hiding a marker in the UI alone is insufficient.

## Stale locations

A location is not necessarily current just because a record exists. Compare its update timestamp with a documented freshness threshold. Show the last update time and label old records as stale.

The precise threshold is a product decision to validate during testing.

## Offline behaviour

- Do not imply that a location was delivered when it is only queued locally.
- Show connection or update status clearly.
- Avoid replaying old queued coordinates as if they were current.
- On reconnection, re-check membership and sharing state before sending a new fix.

## Retention

Define and implement a retention policy before production use. Remove location data when it is no longer needed, and ensure group deletion and membership removal also address associated location records.
