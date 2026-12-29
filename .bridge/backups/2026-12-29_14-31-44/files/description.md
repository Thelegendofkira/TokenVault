# TokenVault

TokenVault is a Spring Boot 3 (Java 21, Maven) ledger service for managing pre-funded token/credit wallets using integer micro-dollars (`long`, where `$1 = 1_000_000`).

## Current Architecture (Phase 2)
- **Infrastructure:** Podman- and Docker-compatible `docker-compose.yml` running PostgreSQL 16 and Apache Kafka (KRaft mode).
- **Database & Migrations:** Spring Data JPA + Flyway (`V1__init.sql`) managing `organizations`, `wallets` (`available_micros`, `reserved_micros`), and `reservations` (`RESERVED`, `SETTLED`).
- **Service Layer:** `@Transactional` `WalletService` with intentionally naive `reserve()` read-check-subtract-save logic (no `@Version` or `FOR UPDATE` locking yet).
- **API & Error Handling:** `POST /v1/wallets`, `POST /v1/reserve`, and `POST /v1/settle` with Jakarta `@Valid` DTOs and `@RestControllerAdvice` (`400`, `402`, `404`).