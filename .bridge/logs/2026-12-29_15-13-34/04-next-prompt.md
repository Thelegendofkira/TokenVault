<execution_report run_id="2026-12-29_15-13-34" repo_name="TokenVault" repo_id="24078b5c">
  <applied_files>
    - UPDATED: src/main/java/com/tokenvault/repository/WalletRepository.java
    - UPDATED: src/main/java/com/tokenvault/service/OrganizationService.java
    - UPDATED: src/test/java/com/tokenvault/OrgSummaryNPlusOneTest.java
  </applied_files>

  <command_results>
    <command cmd="mvn test -Dtest=OrgSummaryNPlusOneTest" cwd="." status="executed" exit_code="0" duration_ms="19873">
      [... 1795 earlier lines truncated; full log saved in .bridge/logs/ ...]
              (available_micros, created_at, organization_id, reserved_micros, updated_at, version, wallet_id) 
          values
              (?, ?, ?, ?, ?, ?, ?)
      Hibernate: 
          select
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at,
              r1_0.wallet_id 
          from
              reservations r1_0 
          where
              r1_0.reservation_id=?
      Hibernate: 
          insert 
          into
              reservations
              (created_at, reserved_micros, settled_micros, status, updated_at, wallet_id, reservation_id) 
          values
              (?, ?, ?, ?, ?, ?, ?)
      Hibernate: 
          select
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at,
              r1_0.wallet_id 
          from
              reservations r1_0 
          where
              r1_0.reservation_id=?
      Hibernate: 
          insert 
          into
              reservations
              (created_at, reserved_micros, settled_micros, status, updated_at, wallet_id, reservation_id) 
          values
              (?, ?, ?, ?, ?, ?, ?)
      Hibernate: 
          select
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at,
              r1_0.wallet_id 
          from
              reservations r1_0 
          where
              r1_0.reservation_id=?
      Hibernate: 
          insert 
          into
              reservations
              (created_at, reserved_micros, settled_micros, status, updated_at, wallet_id, reservation_id) 
          values
              (?, ?, ?, ?, ?, ?, ?)
      Hibernate: 
          select
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at,
              r1_0.wallet_id 
          from
              reservations r1_0 
          where
              r1_0.reservation_id=?
      Hibernate: 
          insert 
          into
              reservations
              (created_at, reserved_micros, settled_micros, status, updated_at, wallet_id, reservation_id) 
          values
              (?, ?, ?, ?, ?, ?, ?)
      Hibernate: 
          select
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at,
              r1_0.wallet_id 
          from
              reservations r1_0 
          where
              r1_0.reservation_id=?
      Hibernate: 
          insert 
          into
              reservations
              (created_at, reserved_micros, settled_micros, status, updated_at, wallet_id, reservation_id) 
          values
              (?, ?, ?, ?, ?, ?, ?)
      
      ================ START: GET /v1/orgs/org-nplus1-fixed-8ebaf212-8813-4cd3-9854-44de0d7e61b4/summary ================
      Hibernate: 
          select
              distinct w1_0.wallet_id,
              w1_0.available_micros,
              w1_0.created_at,
              w1_0.organization_id,
              o1_0.id,
              o1_0.created_at,
              o1_0.name,
              r1_0.wallet_id,
              r1_0.reservation_id,
              r1_0.created_at,
              r1_0.reserved_micros,
              r1_0.settled_micros,
              r1_0.status,
              r1_0.updated_at,
              w1_0.reserved_micros,
              w1_0.updated_at,
              w1_0.version 
          from
              wallets w1_0 
          join
              organizations o1_0 
                  on o1_0.id=w1_0.organization_id 
          left join
              reservations r1_0 
                  on w1_0.wallet_id=r1_0.wallet_id 
          where
              o1_0.id=?
      ================= END: GET /v1/orgs/org-nplus1-fixed-8ebaf212-8813-4cd3-9854-44de0d7e61b4/summary =================
      Total SQL statements executed for 1 GET request: 1
      (Expected: 1 single SELECT with JOIN FETCH + LEFT JOIN FETCH)
      
      [INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 9.475 s -- in com.tokenvault.OrgSummaryNPlusOneTest
      [INFO] 
      [INFO] Results:
      [INFO] 
      [INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
      [INFO] 
      [INFO] ------------------------------------------------------------------------
      [INFO] BUILD SUCCESS
      [INFO] ------------------------------------------------------------------------
      [INFO] Total time:  16.134 s
      [INFO] Finished at: 2026-12-29T15:14:40+05:30
      [INFO] ------------------------------------------------------------------------
    </command>
  </command_results>
</execution_report>
