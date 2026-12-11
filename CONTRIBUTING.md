# Contributing

## Branches

- `feature/*`: isolated implementation work
- `develop`: completed feature integration
- `staging`: release-candidate validation
- `main`: approved portfolio or production deployment

## Standards

- Use DTOs at REST boundaries.
- Keep controllers thin and business behavior in services.
- Use transactions for lead, onboarding, and campaign state changes.
- Use Flyway for every database schema change.
- Never commit credentials or real personally identifiable information.
- Use synthetic data in portfolio environments.
- Add focused tests with each implementation phase.

