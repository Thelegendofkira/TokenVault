# TokenVault

TokenVault is a Spring Boot 3 (Java 21, Maven) ledger service for managing pre-funded token/credit wallets using integer micro-dollars (`long`, where `$1 = 1_000_000`).

## Current Architecture (Phase 3)
- **Infrastructure:** Podman- and Docker-compatible `docker-compose.yml` running PostgreSQL 16 (host port `5434`) and Apache Kafka (KRaft mode).
- **Database & Migrations:** Spring Data JPA + Flyway (`V1__init.sql`, `V2__add_wallet_version.sql`) managing `organizations`, `wallets` (`available_micros`, `reserved_micros`, `version`), and `reservations` (`RESERVED`, `SETTLED`).
- **Concurrency Control (`@Profile`-switched `ReservationStrategy`):**
  - `pessimistic` (default): `SELECT ... FOR UPDATE` via `@Lock(LockModeType.PESSIMISTIC_WRITE)` in `WalletRepository`.
  - `optimistic`: `@Version` optimistic locking with `@Retryable` (max 3 attempts) and `409 Conflict` handling in `GlobalExceptionHandler`.
- **Verification:** 20-thread `CountDownLatch` concurrency tests for both `pessimistic` and `optimistic` profiles.