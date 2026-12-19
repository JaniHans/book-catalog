# catalog-service

Catalog Service of the Polar Bookshop system, built chapter by chapter while following the book
**Cloud Native Spring in Action** (Thomas Vitale).

Book PDF (local only, not in the repo): `C:\Users\ThinkpadT580\Desktop\ebooks\Cloud_Native_Spring_in_Action.pdf`
- Read only the chapter or page range being worked on (max 20 pages per read), not the whole book.
- Prefer the book's approach over alternative solutions. If something is broken because a later chapter
  hasn't been reached yet, explain the cause and leave the fix to the book unless asked otherwise.
- Check only official sources and documentation 
- Offering alternative or updating outdated syntax solutions must reference the current most recent documentation links

## Working rules
- Only suggest code changes. Edit files only when explicitly asked to.

## Stack
- Java 27, Spring Boot 4.2, Spring Cloud 2026.0, Gradle
- Spring Data JDBC + PostgreSQL (`localhost:5432/polardb_catalog`), schema in `src/main/resources/schema.sql`
- Config client pointing at Config Service on `localhost:8888` (`fail-fast: true`)
- App runs on port 9001

## Commands
- Build and test: `./gradlew build`
- Tests only: `./gradlew test`
- Run locally (`testdata` profile): `./gradlew bootRun`

## Known state
- GitHub Actions (`.github/workflows/commit-stage.yml`) fails at the test step. Tests need the config server
  and PostgreSQL, which run locally but not on the CI runner. This is expected to be handled later in the book.
