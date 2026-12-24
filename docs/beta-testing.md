# TourMate Beta 0.1.0 — tester guide

## What is included

This first beta is a local, single-device preview of the TourMate experience.

- Welcome and local profile screens
- Local dashboard
- Create a trip group and generate a six-digit demo invite code
- Open the trip and view the local demo member
- Request foreground location permission
- Read the device's last known location after the user opts in
- Stop the local sharing preview
- Leave a trip and sign out

## Important beta limitations

This build is not yet a multi-device group travel service.

- Profiles are stored locally on the phone; there is no Firebase Authentication.
- Trip groups and invite codes are stored locally; invite codes cannot join a group on another phone.
- Location is read from the phone's last known location only. The app does not continuously track or upload location.
- There is no shared live map or remote member list.
- Location permission is optional. The rest of the local demo can be explored without granting it.

Do not use this preview to coordinate a real trip or to rely on another person's location.

## Install and test

1. Download the APK attached to the GitHub beta release or the `tourmate-beta-debug` workflow artifact.
2. On your Android phone, open the APK.
3. If Android asks, allow installation from the browser or file manager used to download it.
4. Install and open TourMate.
5. Create a local profile using a display name and email address.
6. Create a trip group and note the demo invite code.
7. Open the trip, try enabling location preview, and then stop sharing.
8. Leave the trip and verify that the dashboard no longer shows it.

## Feedback to report

Please include:

- Phone model and Android version
- Which step you were testing
- What you expected to happen
- What actually happened
- A screenshot or screen recording if the issue is visual

Never send passwords, private keys, or precise location screenshots in public issue reports.

## Release status

The APK must pass the GitHub Actions build before it is considered installable. A successful build confirms compilation, not complete device testing. This beta still needs hands-on testing across Android devices.
