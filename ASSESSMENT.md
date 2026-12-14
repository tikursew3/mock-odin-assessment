# Candidate instructions
**Time budget:** 90 minutes core tasks; optional 30 minutes stretch. **Score:** 100 points. Work independently; use official documentation as needed. For realistic practice, avoid AI-generated fixes. This is not a reproduction of Mercor's actual test.

## Scenario
A retail inventory service was handed over after a problematic release. Restore functionality and delivery confidence without rewriting the application. Preserve existing API paths and seed data. No external accounts or production credentials are required.

## Tickets and scoring
1. **Repository investigation (10):** reproduce baseline failures, identify architecture and record evidence and hypotheses in REPORT.md.
2. **Business logic (15):** reservations must subtract positive amounts, permit exact available stock, reject overselling without mutation, and reject zero/negative amounts even when invoked outside HTTP.
3. **REST contract (15):** GET unknown SKU returns 404; POST insufficient stock returns 409; invalid/missing amount or malformed JSON returns 400; successful reservation returns 200 with updated product. Existing list endpoint remains functional. Avoid exposing stack traces.
4. **Database (10):** start with PostgreSQL and Flyway; schema validation must pass; preserve existing seed rows and support upgrades from the supplied V1 migration without editing applied migration history.
5. **Tests (15):** all supplied tests must pass without weakening or deleting them. Add regression tests for error responses and at least one persistence or end-to-end check (automated or reproducible script).
6. **Docker (10):** clean Compose startup must make app and DB usable; health endpoint returns UP; data survives normal container restart.
7. **CI/CD (15):** GitHub Actions must build using a compatible JDK, run tests, fail on test failure, and publish the runnable Maven artifact. If no GitHub runner is available, document local equivalent checks and mark hosted CI unverified.
8. **Engineering communication (10):** explain root causes, changes, tradeoffs, test evidence and remaining risks. Keep changes focused and use meaningful Git commits.

## Acceptance examples (fresh seed database)
- GET /actuator/health -> 200, UP
- GET /api/products -> two seed products
- GET /api/products/KB-100 -> quantity 10, price 49.99
- GET /api/products/KB-100/value -> value 499.90 (price multiplied by quantity)
- POST /api/products/KB-100/reserve with JSON {"amount":3} -> quantity 7
- POST same endpoint with {"amount":7} -> quantity 0
- POST same endpoint with {"amount":1} -> 409; quantity remains 0
- POST with {"amount":0}, {"amount":-1}, or {} -> 400
- GET /api/products/UNKNOWN -> 404

The value calculation is part of ticket 2. Example commands are in scripts/smoke.sh; the script mutates stock and assumes a fresh database. Run only against this local exercise.

## Optional stretch (not required for 100 points)
Prevent concurrent reservations from overselling, demonstrate with a concurrent integration test, and explain transaction/locking tradeoffs. Consider container hardening and readiness. Do not spend core assessment time on these until required tasks are done.

## Submission
Complete REPORT.md. Include source changes, Git diff or commits, Maven test summary, and Compose/HTTP evidence. Do not include credentials beyond supplied local defaults. If time expires, submit partial work and explain blockers. Zip the project excluding target, .idea and .git, or submit a patch plus report.
