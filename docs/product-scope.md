# TourMate Product Scope

## Purpose

TourMate is an Android companion for friends travelling together. It helps a group see where participating members are and coordinate without repeatedly asking everyone to share their whereabouts manually.

## Primary users

- A trip organiser who creates a tour group and invites friends.
- A participant who joins a group and chooses when to share their location.

## MVP goals

1. Let users register and sign in.
2. Let an authenticated user create a tour group.
3. Let invited users join an existing group.
4. Let group members share their current location while sharing is enabled.
5. Show participating members and their latest known positions on a group map.
6. Display when each location was last updated.
7. Let a user stop sharing, leave a group, and let an authorised owner delete a group.

## Out of scope for the first MVP

- Emergency SOS dispatch and emergency-service integration.
- Public discovery of groups.
- Background tracking that continues after a user stops sharing.
- Continuous tracking when the user has not granted the required permission.
- Payments, bookings, chat, and social feeds.
- Multi-platform clients beyond the Android application.

Meeting points and SOS alerts may be considered after the core location-sharing flow is stable and reviewed.

## Product principles

- Sharing is explicit, visible, and reversible.
- Only members of a group can access that group's location data.
- A stale location must be distinguishable from a current one.
- The app should remain useful when a member temporarily loses connectivity.
- Minimise location collection and retention.

## MVP success criteria

A small tour group can sign in, create or join one group, enable sharing, see other sharing members on a map, understand the freshness of each position, and stop sharing or leave without ambiguity.
