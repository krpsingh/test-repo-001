# AGENTS.md — generated application

Instructions for coding agents working in this repository.

## Stack
Java 21 · Spring Boot 4.1.3 · Spring MVC · Spring Data JPA · Flyway · PostgreSQL (H2 in PostgreSQL mode for tests).
Base package `com.example.app`, one sub-package per business module (for example `com.example.app.customer`).

## Rules
- Implement the smallest coherent change for the assigned task; keep existing behaviour and tests passing.
- Layers per module: `*Controller` (REST, records for request/response), `*Service` (transactions), `*Repository`
  (Spring Data JPA), JPA entities. Never return entities from controllers.
- Schema changes only in new Flyway migrations `src/main/resources/db/migration/V<n>__<name>.sql`; never edit
  `V1__baseline.sql` or other existing migrations. `ddl-auto` stays `validate`.
- Validate input with Jakarta Bean Validation; map errors to RFC 9457 Problem Details.
- Add or update tests for every acceptance criterion; name them after the criterion (`AC-FR-001-1 ...`).
- Never delete or disable tests, never weaken security, never add secrets or credentials.
- Only use the dependencies already in `pom.xml` (builds run offline in the sandbox).
