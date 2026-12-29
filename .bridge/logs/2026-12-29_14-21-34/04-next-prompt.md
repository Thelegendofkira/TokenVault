<execution_report run_id="2026-12-29_14-21-34" repo_name="TokenVault" repo_id="24078b5c">
  <applied_files>
    - UPDATED: src/main/java/com/tokenvault/repository/ReservationRepository.java
    - CREATED: src/test/java/com/tokenvault/WalletConcurrencyBreakTest.java
  </applied_files>

  <command_results>
    <command cmd="mvn test -Dtest=WalletConcurrencyBreakTest" cwd="." status="executed" exit_code="1" duration_ms="10975">
      [INFO] Scanning for projects...
      [INFO] 
      [INFO] ---------------------< com.tokenvault:token-vault >---------------------
      [INFO] Building token-vault 0.0.1-SNAPSHOT
      [INFO]   from pom.xml
      [INFO] --------------------------------[ jar ]---------------------------------
      [INFO] 
      [INFO] --- resources:3.3.1:resources (default-resources) @ token-vault ---
      [INFO] Copying 1 resource from src\main\resources to target\classes
      [INFO] Copying 1 resource from src\main\resources to target\classes
      [INFO] 
      [INFO] --- compiler:3.13.0:compile (default-compile) @ token-vault ---
      [INFO] Recompiling the module because of changed source code.
      [INFO] Compiling 21 source files with javac [debug parameters release 21] to target\classes
      [INFO] 
      [INFO] --- resources:3.3.1:testResources (default-testResources) @ token-vault ---
      [INFO] Copying 1 resource from src\test\resources to target\test-classes
      [INFO] 
      [INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ token-vault ---
      [INFO] Recompiling the module because of changed dependency.
      [INFO] Compiling 2 source files with javac [debug parameters release 21] to target\test-classes
      [INFO] 
      [INFO] --- surefire:3.5.2:test (default-test) @ token-vault ---
      [INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
      [INFO] 
      [INFO] -------------------------------------------------------
      [INFO]  T E S T S
      [INFO] -------------------------------------------------------
      [INFO] Running com.tokenvault.WalletConcurrencyBreakTest
      14:21:55.472 [main] INFO org.springframework.test.context.support.AnnotationConfigContextLoaderUtils -- Could not detect default configuration classes for test class [com.tokenvault.WalletConcurrencyBreakTest]: WalletConcurrencyBreakTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
      14:21:55.575 [main] INFO org.springframework.boot.test.context.SpringBootTestContextBootstrapper -- Found @SpringBootConfiguration com.tokenvault.TokenVaultApplication for test class com.tokenvault.WalletConcurrencyBreakTest
      
        .   ____          _            __ _ _
       /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
      ( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
       \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
        '  |____| .__|_| |_|_| |_\__, | / / / /
       =========|_|==============|___/=/_/_/_/
      
       :: Spring Boot ::                (v3.4.1)
      
      2026-12-29T14:21:55.975+05:30  INFO 25476 --- [token-vault] [           main] c.tokenvault.WalletConcurrencyBreakTest  : Starting WalletConcurrencyBreakTest using Java 21.0.12 with PID 25476 (started by jmandadi in C:\personal\learning\TokenVault)
      2026-12-29T14:21:55.977+05:30  INFO 25476 --- [token-vault] [           main] c.tokenvault.WalletConcurrencyBreakTest  : The following 1 profile is active: "test"
      2026-12-29T14:21:56.585+05:30  INFO 25476 --- [token-vault] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data JPA repositories in DEFAULT mode.
      2026-12-29T14:21:56.646+05:30  INFO 25476 --- [token-vault] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 48 ms. Found 3 JPA repository interfaces.
      2026-12-29T14:21:57.143+05:30  INFO 25476 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Starting...
      2026-12-29T14:21:57.350+05:30  INFO 25476 --- [token-vault] [           main] com.zaxxer.hikari.pool.HikariPool        : HikariPool-1 - Added connection conn0: url=jdbc:h2:mem:tokenvault user=SA
      2026-12-29T14:21:57.351+05:30  INFO 25476 --- [token-vault] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Start completed.
      2026-12-29T14:21:57.396+05:30  INFO 25476 --- [token-vault] [           main] org.flywaydb.core.FlywayExecutor         : Database: jdbc:h2:mem:tokenvault (H2 2.3)
      2026-12-29T14:21:57.403+05:30  WARN 25476 --- [token-vault] [           main] o.f.c.internal.database.base.Database    : Flyway upgrade recommended: H2 2.3.232 is newer than this version of Flyway and support has not been tested. The latest supported version of H2 is 2.2.224.
      2026-12-29T14:21:57.432+05:30  INFO 25476 --- [token-vault] [           main] o.f.c.i.s.JdbcTableSchemaHistory         : Schema history table "public"."flyway_schema_history" does not exist yet
      2026-12-29T14:21:57.435+05:30  INFO 25476 --- [token-vault] [           main] o.f.core.internal.command.DbValidate     : Successfully validated 1 migration (execution time 00:00.017s)
      2026-12-29T14:21:57.444+05:30  INFO 25476 --- [token-vault] [           main] o.f.c.i.s.JdbcTableSchemaHistory         : Creating Schema History table "public"."flyway_schema_history" ...
      2026-12-29T14:21:57.477+05:30  INFO 25476 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Current version of schema "public": << Empty Schema >>
      2026-12-29T14:21:57.492+05:30  INFO 25476 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Migrating schema "public" to version "1 - init"
      2026-12-29T14:21:57.510+05:30  INFO 25476 --- [token-vault] [           main] o.f.core.internal.command.DbMigrate      : Successfully applied 1 migration to schema "public", now at version v1 (execution time 00:00.006s)
      2026-12-29T14:21:57.628+05:30  INFO 25476 --- [token-vault] [           main] o.hibernate.jpa.internal.util.LogHelper  : HHH000204: Processing PersistenceUnitInfo [name: default]
      2026-12-29T14:21:57.710+05:30  INFO 25476 --- [token-vault] [           main] org.hibernate.Version                    : HHH000412: Hibernate ORM core version 6.6.4.Final
      2026-12-29T14:21:57.737+05:30  INFO 25476 --- [token-vault] [           main] o.h.c.internal.RegionFactoryInitiator    : HHH000026: Second-level cache disabled
      2026-12-29T14:21:57.958+05:30  INFO 25476 --- [token-vault] [           main] o.s.o.j.p.SpringPersistenceUnitInfo      : No LoadTimeWeaver setup: ignoring JPA class transformer
      2026-12-29T14:21:58.043+05:30  INFO 25476 --- [token-vault] [           main] org.hibernate.orm.connections.pooling    : HHH10001005: Database info:
      	Database JDBC URL [Connecting through datasource 'HikariDataSource (HikariPool-1)']
      	Database driver: undefined/unknown
      	Database version: 2.3.232
      	Autocommit mode: undefined/unknown
      	Isolation level: undefined/unknown
      	Minimum pool size: undefined/unknown
      	Maximum pool size: undefined/unknown
      2026-12-29T14:21:58.779+05:30  INFO 25476 --- [token-vault] [           main] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
      2026-12-29T14:21:58.794+05:30  INFO 25476 --- [token-vault] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
      2026-12-29T14:21:59.809+05:30  INFO 25476 --- [token-vault] [           main] c.tokenvault.WalletConcurrencyBreakTest  : Started WalletConcurrencyBreakTest in 4.099 seconds (process running for 4.939)
      Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build what is described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html#0.3
      Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
      WARNING: A Java agent has been loaded dynamically (C:\Users\jmandadi\.m2\repository\net\bytebuddy\byte-buddy-agent\1.15.11\byte-buddy-agent-1.15.11.jar)
      WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
      WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
      WARNING: Dynamic loading of agents will be disallowed by default in a future release
      ================ CONCURRENCY BREAK EXPERIMENT ================
      Wallet ID                  : wallet-race-080271d8-1f8b-4779-a19a-2bd697e939f8
      Initial Balance (micros)   : 1000000 ($1.00)
      Concurrent Requests        : 20 x 200000 ($0.20)
      Expected Successes         : 5 (Expected available_micros: 0)
      --------------------------------------------------------------
      Actual Successes           : 20
      Actual 402 Rejections      : 0
      Actual Other Errors        : 0
      Final available_micros     : 800000
      Final reserved_micros      : 200000
      Total RESERVED rows in DB  : 20
      ==============================================================
      [ERROR] Tests run: 1, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 5.455 s <<< FAILURE! -- in com.tokenvault.WalletConcurrencyBreakTest
      [ERROR] com.tokenvault.WalletConcurrencyBreakTest.shouldExposeLostUpdateAndDoubleSpendUnder20ConcurrentReserves -- Time elapsed: 0.968 s <<< FAILURE!
      org.opentest4j.AssertionFailedError: Exactly 5 reserves of $0.20 should succeed for a $1.00 wallet ==> expected: <5> but was: <20>
      	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
      	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
      	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
      	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:150)
      	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:563)
      	at com.tokenvault.WalletConcurrencyBreakTest.shouldExposeLostUpdateAndDoubleSpendUnder20ConcurrentReserves(WalletConcurrencyBreakTest.java:102)
      	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
      	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
      	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
      
      [INFO] 
      [INFO] Results:
      [INFO] 
      [ERROR] Failures: 
      [ERROR]   WalletConcurrencyBreakTest.shouldExposeLostUpdateAndDoubleSpendUnder20ConcurrentReserves:102 Exactly 5 reserves of $0.20 should succeed for a $1.00 wallet ==> expected: <5> but was: <20>
      [INFO] 
      [ERROR] Tests run: 1, Failures: 1, Errors: 0, Skipped: 0
      [INFO] 
      [INFO] ------------------------------------------------------------------------
      [INFO] BUILD FAILURE
      [INFO] ------------------------------------------------------------------------
      [INFO] Total time:  9.509 s
      [INFO] Finished at: 2026-12-29T14:22:00+05:30
      [INFO] ------------------------------------------------------------------------
      [ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project token-vault: There are test failures.
      [ERROR] 
      [ERROR] See C:\personal\learning\TokenVault\target\surefire-reports for the individual test results.
      [ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
      [ERROR] -> [Help 1]
      [ERROR] 
      [ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
      [ERROR] Re-run Maven using the -X switch to enable full debug logging.
      [ERROR] 
      [ERROR] For more information about the errors and possible solutions, please read the following articles:
      [ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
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
  │   │   │           │   └── WalletService.java
  │   │   │           └── TokenVaultApplication.java
  │   │   └── resources/
  │   │       ├── db/
  │   │       │   └── migration/
  │   │       │       └── V1__init.sql
  │   │       └── application.yml
  │   └── test/
  │       ├── java/
  │       │   └── com/
  │       │       └── tokenvault/
  │       │           ├── WalletConcurrencyBreakTest.java
  │       │           └── WalletControllerTest.java
  │       └── resources/
  │           └── application-test.yml
  ├── .gitignore
  ├── description.md
  ├── docker-compose.yml
  └── pom.xml
  </directory_tree>
</execution_report>
