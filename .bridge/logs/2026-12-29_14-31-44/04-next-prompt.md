<execution_report run_id="2026-12-29_14-31-44" repo_name="TokenVault" repo_id="24078b5c">
  <applied_files>
    - UPDATED: pom.xml
    - CREATED: src/main/resources/db/migration/V2__add_wallet_version.sql
    - UPDATED: src/main/java/com/tokenvault/TokenVaultApplication.java
    - UPDATED: src/main/java/com/tokenvault/domain/Wallet.java
    - UPDATED: src/main/java/com/tokenvault/repository/WalletRepository.java
    - UPDATED: src/main/java/com/tokenvault/exception/GlobalExceptionHandler.java
    - CREATED: src/main/java/com/tokenvault/service/ReservationStrategy.java
    - CREATED: src/main/java/com/tokenvault/service/PessimisticReservationStrategy.java
    - CREATED: src/main/java/com/tokenvault/service/OptimisticReservationExecutor.java
    - CREATED: src/main/java/com/tokenvault/service/OptimisticReservationStrategy.java
    - UPDATED: src/main/java/com/tokenvault/service/WalletService.java
    - CREATED: src/test/java/com/tokenvault/WalletPessimisticLockingTest.java
    - CREATED: src/test/java/com/tokenvault/WalletOptimisticLockingTest.java
    - UPDATED: description.md
  </applied_files>

  <command_results>
    <command cmd="powershell -NoProfile -Command &quot;Remove-Item -Force -ErrorAction SilentlyContinue 'src/test/java/com/tokenvault/WalletConcurrencyBreakTest.java'&quot;" cwd="." status="executed" exit_code="0" duration_ms="751">
      (no output)
    </command>

    <command cmd="mvn test" cwd="." status="executed" exit_code="0" duration_ms="28125">
      [... 58 earlier lines truncated; full log saved in .bridge/logs/ ...]
      2026-12-29T14:33:01.329+05:30  INFO 17808 --- [token-vault] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 104 ms. Found 3 JPA repository interfaces.
      2026-12-29T14:33:02.679+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Starting...
      2026-12-29T14:33:02.987+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.pool.HikariPool        : HikariPool-1 - Added connection conn0: url=jdbc:h2:mem:tokenvault user=SA
      2026-12-29T14:33:02.990+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Start completed.
      2026-12-29T14:33:03.072+05:30  INFO 17808 --- [token-vault] [           main] org.flywaydb.core.FlywayExecutor         : Database: jdbc:h2:mem:tokenvault (H2 2.3)
      2026-12-29T14:33:03.082+05:30  WARN 17808 --- [token-vault] [           main] o.f.c.internal.database.base.Database    : Flyway upgrade recommended: H2 2.3.232 is newer than this version of Flyway and support has not been tested. The latest supported version of H2 is 2.2.224.
      2026-12-29T14:33:03.114+05:30  INFO 17808 --- [token-vault] [           main] o.f.c.i.s.JdbcTableSchemaHistory         : Schema history table "public"."flyway_schema_history" does not exist yet
      2026-12-29T14:33:03.117+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbValidate     : Successfully validated 2 migrations (execution time 00:00.016s)
      2026-12-29T14:33:03.128+05:30  INFO 17808 --- [token-vault] [           main] o.f.c.i.s.JdbcTableSchemaHistory         : Creating Schema History table "public"."flyway_schema_history" ...
      2026-12-29T14:33:03.189+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Current version of schema "public": << Empty Schema >>
      2026-12-29T14:33:03.209+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Migrating schema "public" to version "1 - init"
      2026-12-29T14:33:03.243+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Migrating schema "public" to version "2 - add wallet version"
      2026-12-29T14:33:03.276+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Successfully applied 2 migrations to schema "public", now at version v2 (execution time 00:00.041s)
      2026-12-29T14:33:03.446+05:30  INFO 17808 --- [token-vault] [           main] o.hibernate.jpa.internal.util.LogHelper  : HHH000204: Processing PersistenceUnitInfo [name: default]
      2026-12-29T14:33:03.511+05:30  INFO 17808 --- [token-vault] [           main] org.hibernate.Version                    : HHH000412: Hibernate ORM core version 6.6.4.Final
      2026-12-29T14:33:03.607+05:30  INFO 17808 --- [token-vault] [           main] o.h.c.internal.RegionFactoryInitiator    : HHH000026: Second-level cache disabled
      2026-12-29T14:33:04.643+05:30  INFO 17808 --- [token-vault] [           main] o.s.o.j.p.SpringPersistenceUnitInfo      : No LoadTimeWeaver setup: ignoring JPA class transformer
      2026-12-29T14:33:04.830+05:30  INFO 17808 --- [token-vault] [           main] org.hibernate.orm.connections.pooling    : HHH10001005: Database info:
      	Database JDBC URL [Connecting through datasource 'HikariDataSource (HikariPool-1)']
      	Database driver: undefined/unknown
      	Database version: 2.3.232
      	Autocommit mode: undefined/unknown
      	Isolation level: undefined/unknown
      	Minimum pool size: undefined/unknown
      	Maximum pool size: undefined/unknown
      2026-12-29T14:33:06.199+05:30  INFO 17808 --- [token-vault] [           main] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
      2026-12-29T14:33:06.221+05:30  INFO 17808 --- [token-vault] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
      2026-12-29T14:33:06.674+05:30  INFO 17808 --- [token-vault] [           main] o.s.d.j.r.query.QueryEnhancerFactory     : Hibernate is in classpath; If applicable, HQL parser will be used.
      2026-12-29T14:33:08.284+05:30  INFO 17808 --- [token-vault] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
      2026-12-29T14:33:08.285+05:30  INFO 17808 --- [token-vault] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
      2026-12-29T14:33:08.287+05:30  INFO 17808 --- [token-vault] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 1 ms
      2026-12-29T14:33:08.338+05:30  INFO 17808 --- [token-vault] [           main] com.tokenvault.WalletControllerTest      : Started WalletControllerTest in 8.688 seconds (process running for 11.335)
      Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build what is described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html#0.3
      WARNING: A Java agent has been loaded dynamically (C:\Users\jmandadi\.m2\repository\net\bytebuddy\byte-buddy-agent\1.15.11\byte-buddy-agent-1.15.11.jar)
      WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
      WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
      WARNING: Dynamic loading of agents will be disallowed by default in a future release
      Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
      [INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 11.55 s -- in com.tokenvault.WalletControllerTest
      [INFO] Running com.tokenvault.WalletOptimisticLockingTest
      2026-12-29T14:33:09.729+05:30  INFO 17808 --- [token-vault] [           main] t.c.s.AnnotationConfigContextLoaderUtils : Could not detect default configuration classes for test class [com.tokenvault.WalletOptimisticLockingTest]: WalletOptimisticLockingTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
      2026-12-29T14:33:09.730+05:30  INFO 17808 --- [token-vault] [           main] .b.t.c.SpringBootTestContextBootstrapper : Found @SpringBootConfiguration com.tokenvault.TokenVaultApplication for test class com.tokenvault.WalletOptimisticLockingTest
      
        .   ____          _            __ _ _
       /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
      ( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
       \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
        '  |____| .__|_| |_|_| |_\__, | / / / /
       =========|_|==============|___/=/_/_/_/
      
       :: Spring Boot ::                (v3.4.1)
      
      2026-12-29T14:33:09.761+05:30  INFO 17808 --- [token-vault] [           main] c.t.WalletOptimisticLockingTest          : Starting WalletOptimisticLockingTest using Java 21.0.12 with PID 17808 (started by jmandadi in C:\personal\learning\TokenVault)
      2026-12-29T14:33:09.763+05:30  INFO 17808 --- [token-vault] [           main] c.t.WalletOptimisticLockingTest          : The following 2 profiles are active: "test", "optimistic"
      2026-12-29T14:33:09.995+05:30  INFO 17808 --- [token-vault] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data JPA repositories in DEFAULT mode.
      2026-12-29T14:33:10.019+05:30  INFO 17808 --- [token-vault] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 23 ms. Found 3 JPA repository interfaces.
      2026-12-29T14:33:10.149+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-2 - Starting...
      2026-12-29T14:33:10.152+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.pool.HikariPool        : HikariPool-2 - Added connection conn10: url=jdbc:h2:mem:tokenvault user=SA
      2026-12-29T14:33:10.153+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-2 - Start completed.
      2026-12-29T14:33:10.156+05:30  INFO 17808 --- [token-vault] [           main] org.flywaydb.core.FlywayExecutor         : Database: jdbc:h2:mem:tokenvault (H2 2.3)
      2026-12-29T14:33:10.158+05:30  WARN 17808 --- [token-vault] [           main] o.f.c.internal.database.base.Database    : Flyway upgrade recommended: H2 2.3.232 is newer than this version of Flyway and support has not been tested. The latest supported version of H2 is 2.2.224.
      2026-12-29T14:33:10.166+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbValidate     : Successfully validated 2 migrations (execution time 00:00.006s)
      2026-12-29T14:33:10.171+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Current version of schema "public": 2
      2026-12-29T14:33:10.172+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Schema "public" is up to date. No migration necessary.
      2026-12-29T14:33:10.193+05:30  INFO 17808 --- [token-vault] [           main] o.hibernate.jpa.internal.util.LogHelper  : HHH000204: Processing PersistenceUnitInfo [name: default]
      2026-12-29T14:33:10.198+05:30  INFO 17808 --- [token-vault] [           main] o.h.c.internal.RegionFactoryInitiator    : HHH000026: Second-level cache disabled
      2026-12-29T14:33:10.210+05:30  INFO 17808 --- [token-vault] [           main] o.s.o.j.p.SpringPersistenceUnitInfo      : No LoadTimeWeaver setup: ignoring JPA class transformer
      2026-12-29T14:33:10.212+05:30  INFO 17808 --- [token-vault] [           main] org.hibernate.orm.connections.pooling    : HHH10001005: Database info:
      	Database JDBC URL [Connecting through datasource 'HikariDataSource (HikariPool-2)']
      	Database driver: undefined/unknown
      	Database version: 2.3.232
      	Autocommit mode: undefined/unknown
      	Isolation level: undefined/unknown
      	Minimum pool size: undefined/unknown
      	Maximum pool size: undefined/unknown
      2026-12-29T14:33:10.318+05:30  INFO 17808 --- [token-vault] [           main] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
      2026-12-29T14:33:10.319+05:30  INFO 17808 --- [token-vault] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
      2026-12-29T14:33:10.507+05:30  INFO 17808 --- [token-vault] [           main] c.t.WalletOptimisticLockingTest          : Started WalletOptimisticLockingTest in 0.774 seconds (process running for 13.503)
      ============= OPTIMISTIC LOCKING (@Version + 3 Retries) =============
      Duration (ms)              : 107
      Actual Successes           : 5
      Actual 402 Rejections      : 15
      Actual 409 Conflicts       : 0
      Actual Other Errors        : 0
      Final available_micros     : 0
      Final reserved_micros      : 1000000
      Final version              : 5
      Total RESERVED rows in DB  : 5
      =====================================================================
      [INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.990 s -- in com.tokenvault.WalletOptimisticLockingTest
      [INFO] Running com.tokenvault.WalletPessimisticLockingTest
      2026-12-29T14:33:10.723+05:30  INFO 17808 --- [token-vault] [           main] t.c.s.AnnotationConfigContextLoaderUtils : Could not detect default configuration classes for test class [com.tokenvault.WalletPessimisticLockingTest]: WalletPessimisticLockingTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
      2026-12-29T14:33:10.726+05:30  INFO 17808 --- [token-vault] [           main] .b.t.c.SpringBootTestContextBootstrapper : Found @SpringBootConfiguration com.tokenvault.TokenVaultApplication for test class com.tokenvault.WalletPessimisticLockingTest
      
        .   ____          _            __ _ _
       /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
      ( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
       \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
        '  |____| .__|_| |_|_| |_\__, | / / / /
       =========|_|==============|___/=/_/_/_/
      
       :: Spring Boot ::                (v3.4.1)
      
      2026-12-29T14:33:10.881+05:30  INFO 17808 --- [token-vault] [           main] c.t.WalletPessimisticLockingTest         : Starting WalletPessimisticLockingTest using Java 21.0.12 with PID 17808 (started by jmandadi in C:\personal\learning\TokenVault)
      2026-12-29T14:33:10.882+05:30  INFO 17808 --- [token-vault] [           main] c.t.WalletPessimisticLockingTest         : The following 2 profiles are active: "test", "pessimistic"
      2026-12-29T14:33:11.020+05:30  INFO 17808 --- [token-vault] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data JPA repositories in DEFAULT mode.
      2026-12-29T14:33:11.031+05:30  INFO 17808 --- [token-vault] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 10 ms. Found 3 JPA repository interfaces.
      2026-12-29T14:33:11.105+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-3 - Starting...
      2026-12-29T14:33:11.107+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.pool.HikariPool        : HikariPool-3 - Added connection conn33: url=jdbc:h2:mem:tokenvault user=SA
      2026-12-29T14:33:11.107+05:30  INFO 17808 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-3 - Start completed.
      2026-12-29T14:33:11.108+05:30  INFO 17808 --- [token-vault] [           main] org.flywaydb.core.FlywayExecutor         : Database: jdbc:h2:mem:tokenvault (H2 2.3)
      2026-12-29T14:33:11.109+05:30  WARN 17808 --- [token-vault] [           main] o.f.c.internal.database.base.Database    : Flyway upgrade recommended: H2 2.3.232 is newer than this version of Flyway and support has not been tested. The latest supported version of H2 is 2.2.224.
      2026-12-29T14:33:11.112+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbValidate     : Successfully validated 2 migrations (execution time 00:00.002s)
      2026-12-29T14:33:11.114+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Current version of schema "public": 2
      2026-12-29T14:33:11.115+05:30  INFO 17808 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Schema "public" is up to date. No migration necessary.
      2026-12-29T14:33:11.130+05:30  INFO 17808 --- [token-vault] [           main] o.hibernate.jpa.internal.util.LogHelper  : HHH000204: Processing PersistenceUnitInfo [name: default]
      2026-12-29T14:33:11.133+05:30  INFO 17808 --- [token-vault] [           main] o.h.c.internal.RegionFactoryInitiator    : HHH000026: Second-level cache disabled
      2026-12-29T14:33:11.141+05:30  INFO 17808 --- [token-vault] [           main] o.s.o.j.p.SpringPersistenceUnitInfo      : No LoadTimeWeaver setup: ignoring JPA class transformer
      2026-12-29T14:33:11.142+05:30  INFO 17808 --- [token-vault] [           main] org.hibernate.orm.connections.pooling    : HHH10001005: Database info:
      	Database JDBC URL [Connecting through datasource 'HikariDataSource (HikariPool-3)']
      	Database driver: undefined/unknown
      	Database version: 2.3.232
      	Autocommit mode: undefined/unknown
      	Isolation level: undefined/unknown
      	Minimum pool size: undefined/unknown
      	Maximum pool size: undefined/unknown
      2026-12-29T14:33:11.207+05:30  INFO 17808 --- [token-vault] [           main] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
      2026-12-29T14:33:11.209+05:30  INFO 17808 --- [token-vault] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
      2026-12-29T14:33:11.350+05:30  INFO 17808 --- [token-vault] [           main] c.t.WalletPessimisticLockingTest         : Started WalletPessimisticLockingTest in 0.621 seconds (process running for 14.346)
      ============ PESSIMISTIC LOCKING (SELECT FOR UPDATE) ============
      Duration (ms)              : 40
      Actual Successes           : 5
      Actual 402 Rejections      : 15
      Actual Other Errors        : 0
      Final available_micros     : 0
      Final reserved_micros      : 1000000
      Total RESERVED rows in DB  : 5
      =================================================================
      [INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.698 s -- in com.tokenvault.WalletPessimisticLockingTest
      [INFO] 
      [INFO] Results:
      [INFO] 
      [INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
      [INFO] 
      [INFO] ------------------------------------------------------------------------
      [INFO] BUILD SUCCESS
      [INFO] ------------------------------------------------------------------------
      [INFO] Total time:  24.739 s
      [INFO] Finished at: 2026-12-29T14:33:11+05:30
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
  │   │   │           │   └── WalletController.java
  │   │   │           ├── domain/
  │   │   │           │   ├── Organization.java
  │   │   │           │   ├── Reservation.java
  │   │   │           │   ├── ReservationStatus.java
  │   │   │           │   └── Wallet.java
  │   │   │           ├── dto/
  │   │   │           │   ├── ApiErrorResponse.java
  │   │   │           │   ├── CreateWalletRequest.java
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
