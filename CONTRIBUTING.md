# Contributing to TourMate

Thank you for helping improve TourMate.

## Working principles

- Keep changes focused and explain why they are needed.
- Prefer small commits with clear messages.
- Do not claim a feature is complete until it has been tested.
- Keep location privacy and backend authorisation in scope for every location-related change.
- Avoid adding dependencies without explaining their purpose.

## Suggested workflow

1. Check the current issues and project documentation.
2. Create a feature branch from the latest `main`.
3. Implement one focused change.
4. Add or update tests where practical.
5. Run the relevant build and test tasks.
6. Review the diff for secrets, debug output, and unrelated changes.
7. Open a pull request with a summary and test evidence.

## Commit message format

Use a short imperative subject with an optional area prefix.

Examples:

- `docs: clarify group membership flow`
- `feat: add group creation screen`
- `fix: stop location updates after opt-out`
- `test: cover invite code validation`

## Pull request checklist

- [ ] The change has a clear purpose.
- [ ] Documentation is updated where needed.
- [ ] Tests are added or updated where appropriate.
- [ ] Build and tests have been run, or limitations are stated.
- [ ] No credentials or personal location data are included.
- [ ] Access control is enforced by the backend, not only the UI.
- [ ] Location sharing remains explicit and reversible.
