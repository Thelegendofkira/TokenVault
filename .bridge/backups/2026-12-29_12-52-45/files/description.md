# TokenVault

TokenVault is a Spring Boot 3 (Java 21, Maven) ledger service for managing pre-funded token/credit wallets using integer micro-dollars (`long`, where `$1 = 1_000_000`).

## Current Architecture (Phase 1)
- **API Layer:** `POST /v1/wallets`, `POST /v1/reserve`, and `POST /v1/settle` with Jakarta `@Valid` request DTOs.
- **Service Layer:** Constructor-injected `WalletService` handling wallet creation, fund reservation, and settlement (with unused reserve refunds or overage charges).
- **Persistence Layer:** In-memory `HashMap` repositories behind repository interfaces (no Postgres or thread-safety yet).
- **Error Handling:** `@RestControllerAdvice` returning structured JSON payloads for `400 Bad Request`, `402 Payment Required` (Insufficient Funds), and `404 Not Found`.