<execution_report run_id="2026-12-29_15-10-35" repo_name="TokenVault" repo_id="24078b5c">
  <applied_files>
    - UPDATED: src/main/resources/application.yml
    - UPDATED: src/test/resources/application-test.yml
    - UPDATED: src/main/java/com/tokenvault/domain/Organization.java
    - UPDATED: src/main/java/com/tokenvault/domain/Wallet.java
    - CREATED: src/main/java/com/tokenvault/dto/OrgSummaryResponse.java
    - CREATED: src/main/java/com/tokenvault/service/OrganizationService.java
    - CREATED: src/main/java/com/tokenvault/controller/OrganizationController.java
    - CREATED: src/test/java/com/tokenvault/OrgSummaryNPlusOneTest.java
  </applied_files>

  <command_results>
    <command cmd="mvn test -Dtest=OrgSummaryNPlusOneTest" cwd="." status="executed" exit_code="0" duration_ms="21902">
      [... 1983 earlier lines truncated; full log saved in .bridge/logs/ ...]
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      Hibernate: 
          select
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at 
          from
              reservations r1_0 
          where
              r1_0.wallet_id=?
      ================= END: GET /v1/orgs/org-nplus1-6b54d887-6234-4686-be73-77197a6eeea5/summary =================
      Total SQL statements executed for 1 GET request: 17
      (Expected: 1 org SELECT + 1 wallets SELECT + 15 per-wallet reservations SELECTs = 17)
      
      [INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 10.77 s -- in com.tokenvault.OrgSummaryNPlusOneTest
      [INFO] 
      [INFO] Results:
      [INFO] 
      [INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
      [INFO] 
      [INFO] ------------------------------------------------------------------------
      [INFO] BUILD SUCCESS
      [INFO] ------------------------------------------------------------------------
      [INFO] Total time:  17.790 s
      [INFO] Finished at: 2026-12-29T15:11:00+05:30
      [INFO] ------------------------------------------------------------------------
    </command>
  </command_results>

  <directory_tree>
  ├── .idea/
  │   ├── codeStyles/
  │   │   └── codeStyleConfig.xml
  │   ├── .gitignore
  │   ├── compiler.xml
  │   ├── encodings.xml
  │   ├── jarRepositories.xml
  │   ├── misc.xml
  │   ├── TokenVault.iml
  │   └── workspace.xml
  ├── src/
  │   ├── main/
  │   │   ├── java/
  │   │   │   └── com/
  │   │   │       └── tokenvault/
  │   │   │           ├── controller/
  │   │   │           │   ├── OrganizationController.java
  │   │   │           │   └── WalletController.java
  │   │   │           ├── domain/
  │   │   │           │   ├── Organization.java
  │   │   │           │   ├── Reservation.java
  │   │   │           │   ├── ReservationStatus.java
  │   │   │           │   └── Wallet.java
  │   │   │           ├── dto/
  │   │   │           │   ├── ApiErrorResponse.java
  │   │   │           │   ├── CreateWalletRequest.java
  │   │   │           │   ├── OrgSummaryResponse.java
  │   │   │           │   ├── ReserveRequest.java
  │   │   │           │   ├── ReserveResponse.java
  │   │   │           │   ├── SettleRequest.java
  │   │   │           │   ├── SettleResponse.java
  │   │   │           │   └── WalletResponse.java
  │   │   │           ├── exception/
  │   │   │           │   ├── BadRequestException.java
  │   │   │           │   ├── GlobalExceptionHandler.java
  │   │   │           │   ├── InsufficientFundsException.java
  │   │   │           │   └── ResourceNotFoundException.java
  │   │   │           ├── repository/
  │   │   │           │   ├── OrganizationRepository.java
  │   │   │           │   ├── ReservationRepository.java
  │   │   │           │   └── WalletRepository.java
  │   │   │           ├── service/
  │   │   │           │   ├── OptimisticReservationExecutor.java
  │   │   │           │   ├── OptimisticReservationStrategy.java
  │   │   │           │   ├── OrganizationService.java
  │   │   │           │   ├── PessimisticReservationStrategy.java
  │   │   │           │   ├── ReservationStrategy.java
  │   │   │           │   └── WalletService.java
  │   │   │           └── TokenVaultApplication.java
  │   │   └── resources/
  │   │       ├── db/
  │   │       │   └── migration/
  │   │       │       ├── V1__init.sql
  │   │       │       └── V2__add_wallet_version.sql
  │   │       └── application.yml
  │   └── test/
  │       ├── java/
  │       │   └── com/
  │       │       └── tokenvault/
  │       │           ├── OrgSummaryNPlusOneTest.java
  │       │           ├── WalletControllerTest.java
  │       │           ├── WalletOptimisticLockingTest.java
  │       │           └── WalletPessimisticLockingTest.java
  │       └── resources/
  │           └── application-test.yml
  ├── .gitignore
  ├── description.md
  ├── docker-compose.yml
  └── pom.xml
  </directory_tree>
</execution_report>
