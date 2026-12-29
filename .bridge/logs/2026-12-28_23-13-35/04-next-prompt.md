<execution_report run_id="2026-12-28_23-13-35" repo_name="TokenVault" repo_id="24078b5c">
  <applied_files>
    - CREATED: description.md
    - CREATED: .gitignore
    - CREATED: pom.xml
    - CREATED: src/main/resources/application.yml
    - CREATED: src/main/java/com/tokenvault/TokenVaultApplication.java
    - CREATED: src/main/java/com/tokenvault/domain/ReservationStatus.java
    - CREATED: src/main/java/com/tokenvault/domain/Wallet.java
    - CREATED: src/main/java/com/tokenvault/domain/Reservation.java
    - CREATED: src/main/java/com/tokenvault/repository/WalletRepository.java
    - CREATED: src/main/java/com/tokenvault/repository/InMemoryWalletRepository.java
    - CREATED: src/main/java/com/tokenvault/repository/ReservationRepository.java
    - CREATED: src/main/java/com/tokenvault/repository/InMemoryReservationRepository.java
    - CREATED: src/main/java/com/tokenvault/dto/CreateWalletRequest.java
    - CREATED: src/main/java/com/tokenvault/dto/WalletResponse.java
    - CREATED: src/main/java/com/tokenvault/dto/ReserveRequest.java
    - CREATED: src/main/java/com/tokenvault/dto/ReserveResponse.java
    - CREATED: src/main/java/com/tokenvault/dto/SettleRequest.java
    - CREATED: src/main/java/com/tokenvault/dto/SettleResponse.java
    - CREATED: src/main/java/com/tokenvault/dto/ApiErrorResponse.java
    - CREATED: src/main/java/com/tokenvault/exception/BadRequestException.java
    - CREATED: src/main/java/com/tokenvault/exception/InsufficientFundsException.java
    - CREATED: src/main/java/com/tokenvault/exception/ResourceNotFoundException.java
    - CREATED: src/main/java/com/tokenvault/exception/GlobalExceptionHandler.java
    - CREATED: src/main/java/com/tokenvault/service/WalletService.java
    - CREATED: src/main/java/com/tokenvault/controller/WalletController.java
    - CREATED: src/test/java/com/tokenvault/WalletControllerTest.java
  </applied_files>

  <command_results>
    <command cmd="mvn test" cwd="." status="executed" exit_code="0" duration_ms="25308">
      [... 533 earlier lines truncated; full log saved in .bridge/logs/ ...]
      Progress (1): 3.2/334 kBProgress (1): 20/334 kB Progress (1): 28/334 kBProgress (1): 44/334 kBProgress (1): 61/334 kBProgress (2): 61/334 kB | 8.2/29 kBProgress (2): 61/334 kB | 25/29 kB Progress (2): 61/334 kB | 29 kB   Progress (2): 77/334 kB | 29 kBProgress (2): 93/334 kB | 29 kBProgress (2): 110/334 kB | 29 kBProgress (3): 110/334 kB | 29 kB | 7.3/26 kBProgress (3): 126/334 kB | 29 kB | 7.3/26 kBProgress (3): 142/334 kB | 29 kB | 7.3/26 kBProgress (3): 159/334 kB | 29 kB | 7.3/26 kB                                            Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-compiler-api/2.15.0/plexus-compiler-api-2.15.0.jar (29 kB at 1.0 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-utils/4.0.0/plexus-utils-4.0.0.jar
      Progress (3): 159/334 kB | 7.3/26 kB | 5.2 kBProgress (3): 175/334 kB | 7.3/26 kB | 5.2 kBProgress (3): 192/334 kB | 7.3/26 kB | 5.2 kB                                             Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-compiler-manager/2.15.0/plexus-compiler-manager-2.15.0.jar (5.2 kB at 154 kB/s)
      Progress (2): 192/334 kB | 24/26 kBProgress (2): 208/334 kB | 24/26 kBProgress (2): 216/334 kB | 24/26 kBProgress (2): 233/334 kB | 24/26 kBProgress (3): 233/334 kB | 24/26 kB | 3.2/93 kBProgress (3): 249/334 kB | 24/26 kB | 3.2/93 kBProgress (3): 249/334 kB | 24/26 kB | 11/93 kB Progress (3): 249/334 kB | 26 kB | 11/93 kB   Progress (3): 265/334 kB | 26 kB | 11/93 kBProgress (3): 282/334 kB | 26 kB | 11/93 kBProgress (3): 298/334 kB | 26 kB | 11/93 kBProgress (3): 314/334 kB | 26 kB | 11/93 kBProgress (3): 331/334 kB | 26 kB | 11/93 kBProgress (3): 334 kB | 26 kB | 11/93 kB    Progress (3): 334 kB | 26 kB | 28/93 kB                                       Downloaded from central: https://repo.maven.apache.org/maven2/com/thoughtworks/qdox/qdox/2.0.3/qdox-2.0.3.jar (334 kB at 7.4 MB/s)
      Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-compiler-javac/2.15.0/plexus-compiler-javac-2.15.0.jar (26 kB at 584 kB/s)
      Progress (1): 44/93 kBProgress (2): 44/93 kB | 7.7/192 kBProgress (2): 44/93 kB | 16/192 kB Progress (2): 61/93 kB | 16/192 kBProgress (2): 61/93 kB | 25/192 kBProgress (2): 61/93 kB | 41/192 kBProgress (2): 61/93 kB | 57/192 kBProgress (2): 61/93 kB | 74/192 kBProgress (2): 77/93 kB | 74/192 kBProgress (2): 77/93 kB | 90/192 kBProgress (2): 77/93 kB | 106/192 kBProgress (2): 93 kB | 106/192 kB   Progress (2): 93 kB | 123/192 kBProgress (2): 93 kB | 139/192 kBProgress (2): 93 kB | 156/192 kBProgress (2): 93 kB | 172/192 kBProgress (2): 93 kB | 188/192 kBProgress (2): 93 kB | 192 kB                                Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-xml/3.0.0/plexus-xml-3.0.0.jar (93 kB at 1.6 MB/s)
      Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-utils/4.0.0/plexus-utils-4.0.0.jar (192 kB at 3.0 MB/s)
      [INFO] Recompiling the module because of changed dependency.
      [INFO] Compiling 21 source files with javac [debug parameters release 21] to target\classes
      [INFO] 
      [INFO] --- resources:3.3.1:testResources (default-testResources) @ token-vault ---
      [INFO] skip non existing resourceDirectory C:\personal\learning\TokenVault\src\test\resources
      [INFO] 
      [INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ token-vault ---
      [INFO] Recompiling the module because of changed dependency.
      [INFO] Compiling 1 source file with javac [debug parameters release 21] to target\test-classes
      [INFO] 
      [INFO] --- surefire:3.5.2:test (default-test) @ token-vault ---
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-api/3.5.2/surefire-api-3.5.2.pom
      Progress (1): 846 BProgress (1): 2.8 kBProgress (1): 3.5 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-api/3.5.2/surefire-api-3.5.2.pom (3.5 kB at 88 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-logger-api/3.5.2/surefire-logger-api-3.5.2.pom
      Progress (1): 843 BProgress (1): 2.3 kBProgress (1): 3.3 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-logger-api/3.5.2/surefire-logger-api-3.5.2.pom (3.3 kB at 109 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-shared-utils/3.5.2/surefire-shared-utils-3.5.2.pom
      Progress (1): 1.1 kBProgress (1): 4.2 kBProgress (1): 4.7 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-shared-utils/3.5.2/surefire-shared-utils-3.5.2.pom (4.7 kB at 168 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-api/3.5.2/surefire-extensions-api-3.5.2.pom
      Progress (1): 844 BProgress (1): 3.0 kBProgress (1): 3.5 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-api/3.5.2/surefire-extensions-api-3.5.2.pom (3.5 kB at 135 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/maven-surefire-common/3.5.2/maven-surefire-common-3.5.2.pom
      Progress (1): 831 BProgress (1): 4.3 kBProgress (1): 7.4 kBProgress (1): 7.8 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/maven-surefire-common/3.5.2/maven-surefire-common-3.5.2.pom (7.8 kB at 326 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-booter/3.5.2/surefire-booter-3.5.2.pom
      Progress (1): 839 BProgress (1): 3.3 kBProgress (1): 4.8 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-booter/3.5.2/surefire-booter-3.5.2.pom (4.8 kB at 220 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-spi/3.5.2/surefire-extensions-spi-3.5.2.pom
      Progress (1): 879 BProgress (1): 1.8 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-spi/3.5.2/surefire-extensions-spi-3.5.2.pom (1.8 kB at 70 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-util/1.4.1/maven-resolver-util-1.4.1.pom
      Progress (1): 842 BProgress (1): 2.8 kBProgress (1): 2.8 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-util/1.4.1/maven-resolver-util-1.4.1.pom (2.8 kB at 76 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver/1.4.1/maven-resolver-1.4.1.pom
      Progress (1): 769 BProgress (1): 2.2 kBProgress (1): 5.9 kBProgress (1): 9.6 kBProgress (1): 13 kB Progress (1): 16 kBProgress (1): 18 kB                   Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver/1.4.1/maven-resolver-1.4.1.pom (18 kB at 505 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-api/1.4.1/maven-resolver-api-1.4.1.pom
      Progress (1): 843 BProgress (1): 2.6 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-api/1.4.1/maven-resolver-api-1.4.1.pom (2.6 kB at 88 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/shared/maven-common-artifact-filters/3.4.0/maven-common-artifact-filters-3.4.0.pom
      Progress (1): 806 BProgress (1): 2.3 kBProgress (1): 5.4 kBProgress (1): 5.4 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/shared/maven-common-artifact-filters/3.4.0/maven-common-artifact-filters-3.4.0.pom (5.4 kB at 179 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/shared/maven-shared-components/42/maven-shared-components-42.pom
      Progress (1): 809 BProgress (1): 2.3 kBProgress (1): 3.8 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/shared/maven-shared-components/42/maven-shared-components-42.pom (3.8 kB at 130 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/maven-parent/42/maven-parent-42.pom
      Progress (1): 720 BProgress (1): 1.9 kBProgress (1): 5.5 kBProgress (1): 9.9 kBProgress (1): 15 kB Progress (1): 19 kBProgress (1): 23 kBProgress (1): 26 kBProgress (1): 28 kBProgress (1): 31 kBProgress (1): 34 kBProgress (1): 37 kBProgress (1): 40 kBProgress (1): 43 kBProgress (1): 44 kBProgress (1): 49 kBProgress (1): 50 kB                   Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/maven-parent/42/maven-parent-42.pom (50 kB at 2.2 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/apache/32/apache-32.pom
      Progress (1): 734 BProgress (1): 2.0 kBProgress (1): 4.0 kBProgress (1): 6.0 kBProgress (1): 10 kB Progress (1): 16 kBProgress (1): 19 kBProgress (1): 22 kBProgress (1): 24 kB                   Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/apache/32/apache-32.pom (24 kB at 1.1 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-java/1.3.0/plexus-java-1.3.0.pom
      Progress (1): 1.0 kBProgress (1): 4.7 kBProgress (1): 7.9 kBProgress (1): 13 kB Progress (1): 14 kB                   Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-java/1.3.0/plexus-java-1.3.0.pom (14 kB at 503 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/ow2/asm/asm/9.7/asm-9.7.pom
      Progress (1): 1.3 kBProgress (1): 2.4 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/ow2/asm/asm/9.7/asm-9.7.pom (2.4 kB at 95 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/com/thoughtworks/qdox/qdox/2.1.0/qdox-2.1.0.pom
      Progress (1): 887 BProgress (1): 3.4 kBProgress (1): 6.6 kBProgress (1): 11 kB Progress (1): 13 kBProgress (1): 18 kB                   Downloaded from central: https://repo.maven.apache.org/maven2/com/thoughtworks/qdox/qdox/2.1.0/qdox-2.1.0.pom (18 kB at 765 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-api/3.5.2/surefire-api-3.5.2.jar
      Progress (1): 7.4/171 kBProgress (1): 16/171 kB Progress (1): 32/171 kBProgress (1): 48/171 kBProgress (1): 65/171 kBProgress (1): 81/171 kBProgress (1): 97/171 kBProgress (1): 114/171 kBProgress (1): 130/171 kBProgress (1): 147/171 kBProgress (1): 163/171 kBProgress (1): 171 kB                        Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-api/3.5.2/surefire-api-3.5.2.jar (171 kB at 4.5 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-logger-api/3.5.2/surefire-logger-api-3.5.2.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-api/3.5.2/surefire-extensions-api-3.5.2.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/maven-surefire-common/3.5.2/maven-surefire-common-3.5.2.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-shared-utils/3.5.2/surefire-shared-utils-3.5.2.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-booter/3.5.2/surefire-booter-3.5.2.jar
      Progress (1): 7.7/14 kBProgress (1): 7.7/14 kBProgress (1): 14 kB    Progress (2): 14 kB | 3.2/118 kBProgress (3): 14 kB | 3.2/118 kB | 7.7/26 kBProgress (3): 14 kB | 3.2/118 kB | 16/26 kB Progress (3): 14 kB | 3.2/118 kB | 24/26 kBProgress (3): 14 kB | 3.2/118 kB | 26 kB   Progress (4): 14 kB | 3.2/118 kB | 26 kB | 0/2.8 MBProgress (4): 14 kB | 3.2/118 kB | 26 kB | 0/2.8 MBProgress (4): 14 kB | 20/118 kB | 26 kB | 0/2.8 MB                                                   Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-logger-api/3.5.2/surefire-logger-api-3.5.2.jar (14 kB at 522 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-spi/3.5.2/surefire-extensions-spi-3.5.2.jar
      Progress (3): 20/118 kB | 26 kB | 0/2.8 MB                                          Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-api/3.5.2/surefire-extensions-api-3.5.2.jar (26 kB at 962 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-util/1.4.1/maven-resolver-util-1.4.1.jar
      Progress (2): 20/118 kB | 0/2.8 MBProgress (2): 36/118 kB | 0/2.8 MBProgress (2): 36/118 kB | 0.1/2.8 MBProgress (2): 36/118 kB | 0.1/2.8 MBProgress (2): 36/118 kB | 0.1/2.8 MBProgress (3): 36/118 kB | 0.1/2.8 MB | 7.7/311 kBProgress (3): 36/118 kB | 0.1/2.8 MB | 11/311 kB Progress (3): 36/118 kB | 0.1/2.8 MB | 11/311 kBProgress (3): 52/118 kB | 0.1/2.8 MB | 11/311 kBProgress (3): 52/118 kB | 0.1/2.8 MB | 11/311 kBProgress (3): 52/118 kB | 0.1/2.8 MB | 28/311 kBProgress (3): 52/118 kB | 0.1/2.8 MB | 28/311 kBProgress (4): 52/118 kB | 0.1/2.8 MB | 28/311 kB | 7.7/168 kBProgress (4): 52/118 kB | 0.1/2.8 MB | 28/311 kB | 7.7/168 kBProgress (4): 52/118 kB | 0.1/2.8 MB | 28/311 kB | 24/168 kB Progress (4): 52/118 kB | 0.1/2.8 MB | 28/311 kB | 40/168 kBProgress (4): 52/118 kB | 0.2/2.8 MB | 28/311 kB | 40/168 kBProgress (4): 52/118 kB | 0.2/2.8 MB | 28/311 kB | 57/168 kBProgress (4): 52/118 kB | 0.2/2.8 MB | 28/311 kB | 73/168 kBProgress (4): 52/118 kB | 0.2/2.8 MB | 28/311 kB | 90/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 28/311 kB | 90/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 44/311 kB | 90/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 44/311 kB | 106/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 44/311 kB | 106/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 44/311 kB | 122/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 44/311 kB | 122/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 44/311 kB | 139/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 61/311 kB | 139/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 61/311 kB | 139/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 61/311 kB | 155/168 kBProgress (4): 69/118 kB | 0.2/2.8 MB | 61/311 kB | 168 kB    Progress (4): 69/118 kB | 0.2/2.8 MB | 61/311 kB | 168 kBProgress (4): 85/118 kB | 0.2/2.8 MB | 61/311 kB | 168 kBProgress (5): 85/118 kB | 0.2/2.8 MB | 61/311 kB | 168 kB | 7.7/8.2 kBProgress (5): 85/118 kB | 0.2/2.8 MB | 61/311 kB | 168 kB | 8.2 kB    Progress (5): 85/118 kB | 0.2/2.8 MB | 77/311 kB | 168 kB | 8.2 kBProgress (5): 85/118 kB | 0.2/2.8 MB | 77/311 kB | 168 kB | 8.2 kB                                                                  Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-util/1.4.1/maven-resolver-util-1.4.1.jar (168 kB at 2.7 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-api/1.4.1/maven-resolver-api-1.4.1.jar
      Progress (4): 85/118 kB | 0.2/2.8 MB | 93/311 kB | 8.2 kB                                                         Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-extensions-spi/3.5.2/surefire-extensions-spi-3.5.2.jar (8.2 kB at 128 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/shared/maven-common-artifact-filters/3.4.0/maven-common-artifact-filters-3.4.0.jar
      Progress (3): 101/118 kB | 0.2/2.8 MB | 93/311 kBProgress (3): 101/118 kB | 0.2/2.8 MB | 93/311 kBProgress (3): 101/118 kB | 0.2/2.8 MB | 110/311 kBProgress (3): 101/118 kB | 0.3/2.8 MB | 110/311 kBProgress (3): 101/118 kB | 0.3/2.8 MB | 126/311 kBProgress (3): 118 kB | 0.3/2.8 MB | 126/311 kB    Progress (3): 118 kB | 0.3/2.8 MB | 126/311 kBProgress (3): 118 kB | 0.3/2.8 MB | 142/311 kBProgress (3): 118 kB | 0.3/2.8 MB | 142/311 kBProgress (3): 118 kB | 0.3/2.8 MB | 142/311 kBProgress (3): 118 kB | 0.3/2.8 MB | 159/311 kB                                              Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-booter/3.5.2/surefire-booter-3.5.2.jar (118 kB at 1.5 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-java/1.3.0/plexus-java-1.3.0.jar
      Progress (2): 0.3/2.8 MB | 175/311 kBProgress (2): 0.3/2.8 MB | 175/311 kBProgress (2): 0.3/2.8 MB | 192/311 kBProgress (2): 0.3/2.8 MB | 192/311 kBProgress (2): 0.3/2.8 MB | 208/311 kBProgress (2): 0.4/2.8 MB | 208/311 kBProgress (2): 0.4/2.8 MB | 208/311 kBProgress (2): 0.4/2.8 MB | 208/311 kBProgress (3): 0.4/2.8 MB | 208/311 kB | 7.7/149 kBProgress (3): 0.4/2.8 MB | 208/311 kB | 16/149 kB Progress (3): 0.4/2.8 MB | 208/311 kB | 32/149 kBProgress (3): 0.4/2.8 MB | 208/311 kB | 49/149 kBProgress (3): 0.4/2.8 MB | 208/311 kB | 49/149 kBProgress (3): 0.4/2.8 MB | 208/311 kB | 65/149 kBProgress (3): 0.4/2.8 MB | 208/311 kB | 81/149 kBProgress (3): 0.4/2.8 MB | 208/311 kB | 98/149 kBProgress (3): 0.4/2.8 MB | 224/311 kB | 98/149 kBProgress (4): 0.4/2.8 MB | 224/311 kB | 98/149 kB | 3.2/58 kBProgress (4): 0.4/2.8 MB | 224/311 kB | 98/149 kB | 11/58 kB Progress (4): 0.4/2.8 MB | 224/311 kB | 98/149 kB | 28/58 kBProgress (4): 0.4/2.8 MB | 224/311 kB | 98/149 kB | 44/58 kBProgress (4): 0.4/2.8 MB | 224/311 kB | 98/149 kB | 58 kB   Progress (4): 0.4/2.8 MB | 224/311 kB | 114/149 kB | 58 kBProgress (4): 0.4/2.8 MB | 224/311 kB | 131/149 kB | 58 kBProgress (4): 0.4/2.8 MB | 224/311 kB | 147/149 kB | 58 kBProgress (4): 0.4/2.8 MB | 224/311 kB | 149 kB | 58 kB    Progress (4): 0.4/2.8 MB | 224/311 kB | 149 kB | 58 kBProgress (4): 0.4/2.8 MB | 241/311 kB | 149 kB | 58 kBProgress (5): 0.4/2.8 MB | 241/311 kB | 149 kB | 58 kB | 7.7/57 kBProgress (5): 0.4/2.8 MB | 241/311 kB | 149 kB | 58 kB | 16/57 kB                                                                  Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/shared/maven-common-artifact-filters/3.4.0/maven-common-artifact-filters-3.4.0.jar (58 kB at 590 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/ow2/asm/asm/9.7/asm-9.7.jar
      Progress (4): 0.4/2.8 MB | 241/311 kB | 149 kB | 16/57 kBProgress (4): 0.4/2.8 MB | 257/311 kB | 149 kB | 16/57 kB                                                         Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/resolver/maven-resolver-api/1.4.1/maven-resolver-api-1.4.1.jar (149 kB at 1.5 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/com/thoughtworks/qdox/qdox/2.1.0/qdox-2.1.0.jar
      Progress (3): 0.4/2.8 MB | 257/311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 257/311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 257/311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 274/311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 274/311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 290/311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 306/311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 311 kB | 25/57 kB    Progress (3): 0.5/2.8 MB | 311 kB | 25/57 kBProgress (3): 0.5/2.8 MB | 311 kB | 41/57 kBProgress (3): 0.5/2.8 MB | 311 kB | 41/57 kBProgress (3): 0.5/2.8 MB | 311 kB | 41/57 kBProgress (3): 0.6/2.8 MB | 311 kB | 41/57 kBProgress (3): 0.6/2.8 MB | 311 kB | 41/57 kBProgress (3): 0.6/2.8 MB | 311 kB | 41/57 kBProgress (3): 0.6/2.8 MB | 311 kB | 57 kB   Progress (3): 0.6/2.8 MB | 311 kB | 57 kB                                         Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/maven-surefire-common/3.5.2/maven-surefire-common-3.5.2.jar (311 kB at 2.7 MB/s)
      Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/plexus/plexus-java/1.3.0/plexus-java-1.3.0.jar (57 kB at 482 kB/s)
      Progress (1): 0.6/2.8 MBProgress (2): 0.6/2.8 MB | 7.7/348 kBProgress (2): 0.6/2.8 MB | 8.2/348 kBProgress (2): 0.6/2.8 MB | 25/348 kB Progress (2): 0.6/2.8 MB | 41/348 kBProgress (3): 0.6/2.8 MB | 41/348 kB | 7.7/125 kBProgress (3): 0.6/2.8 MB | 41/348 kB | 16/125 kB Progress (3): 0.6/2.8 MB | 41/348 kB | 28/125 kBProgress (3): 0.6/2.8 MB | 57/348 kB | 28/125 kBProgress (3): 0.6/2.8 MB | 57/348 kB | 44/125 kBProgress (3): 0.6/2.8 MB | 57/348 kB | 44/125 kBProgress (3): 0.6/2.8 MB | 57/348 kB | 49/125 kBProgress (3): 0.6/2.8 MB | 74/348 kB | 49/125 kBProgress (3): 0.6/2.8 MB | 74/348 kB | 66/125 kBProgress (3): 0.6/2.8 MB | 74/348 kB | 69/125 kBProgress (3): 0.6/2.8 MB | 74/348 kB | 85/125 kBProgress (3): 0.6/2.8 MB | 74/348 kB | 101/125 kBProgress (3): 0.6/2.8 MB | 90/348 kB | 101/125 kBProgress (3): 0.7/2.8 MB | 90/348 kB | 101/125 kBProgress (3): 0.7/2.8 MB | 90/348 kB | 118/125 kBProgress (3): 0.7/2.8 MB | 90/348 kB | 125 kB    Progress (3): 0.7/2.8 MB | 106/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 123/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 123/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 123/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 139/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 156/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 172/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 188/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 188/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 205/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 213/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 213/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 213/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 229/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 246/348 kB | 125 kBProgress (3): 0.7/2.8 MB | 262/348 kB | 125 kB                                              Downloaded from central: https://repo.maven.apache.org/maven2/org/ow2/asm/asm/9.7/asm-9.7.jar (125 kB at 943 kB/s)
      Progress (2): 0.7/2.8 MB | 279/348 kBProgress (2): 0.7/2.8 MB | 295/348 kBProgress (2): 0.7/2.8 MB | 295/348 kBProgress (2): 0.7/2.8 MB | 311/348 kBProgress (2): 0.8/2.8 MB | 311/348 kBProgress (2): 0.8/2.8 MB | 328/348 kBProgress (2): 0.8/2.8 MB | 344/348 kBProgress (2): 0.8/2.8 MB | 348 kB    Progress (2): 0.8/2.8 MB | 348 kBProgress (2): 0.8/2.8 MB | 348 kB                                 Downloaded from central: https://repo.maven.apache.org/maven2/com/thoughtworks/qdox/qdox/2.1.0/qdox-2.1.0.jar (348 kB at 2.5 MB/s)
      Progress (1): 0.8/2.8 MBProgress (1): 0.8/2.8 MBProgress (1): 0.8/2.8 MBProgress (1): 0.9/2.8 MBProgress (1): 0.9/2.8 MBProgress (1): 0.9/2.8 MBProgress (1): 0.9/2.8 MBProgress (1): 0.9/2.8 MBProgress (1): 0.9/2.8 MBProgress (1): 0.9/2.8 MBProgress (1): 1.0/2.8 MBProgress (1): 1.0/2.8 MBProgress (1): 1.0/2.8 MBProgress (1): 1.0/2.8 MBProgress (1): 1.0/2.8 MBProgress (1): 1.0/2.8 MBProgress (1): 1.1/2.8 MBProgress (1): 1.1/2.8 MBProgress (1): 1.1/2.8 MBProgress (1): 1.1/2.8 MBProgress (1): 1.1/2.8 MBProgress (1): 1.1/2.8 MBProgress (1): 1.2/2.8 MBProgress (1): 1.2/2.8 MBProgress (1): 1.2/2.8 MBProgress (1): 1.2/2.8 MBProgress (1): 1.2/2.8 MBProgress (1): 1.2/2.8 MBProgress (1): 1.3/2.8 MBProgress (1): 1.3/2.8 MBProgress (1): 1.3/2.8 MBProgress (1): 1.3/2.8 MBProgress (1): 1.3/2.8 MBProgress (1): 1.3/2.8 MBProgress (1): 1.4/2.8 MBProgress (1): 1.4/2.8 MBProgress (1): 1.4/2.8 MBProgress (1): 1.4/2.8 MBProgress (1): 1.4/2.8 MBProgress (1): 1.4/2.8 MBProgress (1): 1.5/2.8 MBProgress (1): 1.5/2.8 MBProgress (1): 1.5/2.8 MBProgress (1): 1.5/2.8 MBProgress (1): 1.5/2.8 MBProgress (1): 1.5/2.8 MBProgress (1): 1.6/2.8 MBProgress (1): 1.6/2.8 MBProgress (1): 1.6/2.8 MBProgress (1): 1.6/2.8 MBProgress (1): 1.6/2.8 MBProgress (1): 1.6/2.8 MBProgress (1): 1.7/2.8 MBProgress (1): 1.7/2.8 MBProgress (1): 1.7/2.8 MBProgress (1): 1.7/2.8 MBProgress (1): 1.7/2.8 MBProgress (1): 1.7/2.8 MBProgress (1): 1.7/2.8 MBProgress (1): 1.8/2.8 MBProgress (1): 1.8/2.8 MBProgress (1): 1.8/2.8 MBProgress (1): 1.8/2.8 MBProgress (1): 1.8/2.8 MBProgress (1): 1.8/2.8 MBProgress (1): 1.9/2.8 MBProgress (1): 1.9/2.8 MBProgress (1): 1.9/2.8 MBProgress (1): 1.9/2.8 MBProgress (1): 1.9/2.8 MBProgress (1): 1.9/2.8 MBProgress (1): 2.0/2.8 MBProgress (1): 2.0/2.8 MBProgress (1): 2.0/2.8 MBProgress (1): 2.0/2.8 MBProgress (1): 2.0/2.8 MBProgress (1): 2.0/2.8 MBProgress (1): 2.1/2.8 MBProgress (1): 2.1/2.8 MBProgress (1): 2.1/2.8 MBProgress (1): 2.1/2.8 MBProgress (1): 2.1/2.8 MBProgress (1): 2.1/2.8 MBProgress (1): 2.2/2.8 MBProgress (1): 2.2/2.8 MBProgress (1): 2.2/2.8 MBProgress (1): 2.2/2.8 MBProgress (1): 2.2/2.8 MBProgress (1): 2.2/2.8 MBProgress (1): 2.3/2.8 MBProgress (1): 2.3/2.8 MBProgress (1): 2.3/2.8 MBProgress (1): 2.3/2.8 MBProgress (1): 2.3/2.8 MBProgress (1): 2.3/2.8 MBProgress (1): 2.4/2.8 MBProgress (1): 2.4/2.8 MBProgress (1): 2.4/2.8 MBProgress (1): 2.4/2.8 MBProgress (1): 2.4/2.8 MBProgress (1): 2.4/2.8 MBProgress (1): 2.5/2.8 MBProgress (1): 2.5/2.8 MBProgress (1): 2.5/2.8 MBProgress (1): 2.5/2.8 MBProgress (1): 2.5/2.8 MBProgress (1): 2.5/2.8 MBProgress (1): 2.5/2.8 MBProgress (1): 2.6/2.8 MBProgress (1): 2.6/2.8 MBProgress (1): 2.6/2.8 MBProgress (1): 2.6/2.8 MBProgress (1): 2.6/2.8 MBProgress (1): 2.6/2.8 MBProgress (1): 2.7/2.8 MBProgress (1): 2.7/2.8 MBProgress (1): 2.7/2.8 MBProgress (1): 2.7/2.8 MBProgress (1): 2.7/2.8 MBProgress (1): 2.7/2.8 MBProgress (1): 2.8/2.8 MBProgress (1): 2.8/2.8 MBProgress (1): 2.8/2.8 MBProgress (1): 2.8/2.8 MBProgress (1): 2.8/2.8 MBProgress (1): 2.8/2.8 MBProgress (1): 2.8 MB                        Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-shared-utils/3.5.2/surefire-shared-utils-3.5.2.jar (2.8 MB at 5.7 MB/s)
      [INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-junit-platform/3.5.2/surefire-junit-platform-3.5.2.pom
      Progress (1): 834 BProgress (1): 3.1 kBProgress (1): 5.7 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-junit-platform/3.5.2/surefire-junit-platform-3.5.2.pom (5.7 kB at 204 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-providers/3.5.2/surefire-providers-3.5.2.pom
      Progress (1): 855 BProgress (1): 2.6 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-providers/3.5.2/surefire-providers-3.5.2.pom (2.6 kB at 104 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/common-java5/3.5.2/common-java5-3.5.2.pom
      Progress (1): 849 BProgress (1): 2.6 kBProgress (1): 2.8 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/common-java5/3.5.2/common-java5-3.5.2.pom (2.8 kB at 115 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-engine/1.9.3/junit-platform-engine-1.9.3.pom
      Progress (1): 959 BProgress (1): 3.2 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-engine/1.9.3/junit-platform-engine-1.9.3.pom (3.2 kB at 133 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/opentest4j/opentest4j/1.2.0/opentest4j-1.2.0.pom
      Progress (1): 1.2 kBProgress (1): 1.7 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/opentest4j/opentest4j/1.2.0/opentest4j-1.2.0.pom (1.7 kB at 60 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-commons/1.9.3/junit-platform-commons-1.9.3.pom
      Progress (1): 972 BProgress (1): 2.8 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-commons/1.9.3/junit-platform-commons-1.9.3.pom (2.8 kB at 79 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.9.3/junit-platform-launcher-1.9.3.pom
      Progress (1): 975 BProgress (1): 3.0 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.9.3/junit-platform-launcher-1.9.3.pom (3.0 kB at 126 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-junit-platform/3.5.2/surefire-junit-platform-3.5.2.jar
      Progress (1): 7.4/27 kBProgress (1): 8.2/27 kBProgress (1): 25/27 kB Progress (1): 27 kB                      Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/surefire-junit-platform/3.5.2/surefire-junit-platform-3.5.2.jar (27 kB at 1.1 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/common-java5/3.5.2/common-java5-3.5.2.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-engine/1.9.3/junit-platform-engine-1.9.3.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-commons/1.9.3/junit-platform-commons-1.9.3.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/opentest4j/opentest4j/1.2.0/opentest4j-1.2.0.jar
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.9.3/junit-platform-launcher-1.9.3.jar
      Progress (1): 7.7/189 kBProgress (2): 7.7/189 kB | 7.7/18 kBProgress (2): 7.7/189 kB | 16/18 kB Progress (2): 16/189 kB | 16/18 kB Progress (2): 16/189 kB | 18 kB   Progress (2): 32/189 kB | 18 kBProgress (2): 49/189 kB | 18 kBProgress (3): 49/189 kB | 18 kB | 3.2/103 kBProgress (3): 49/189 kB | 18 kB | 20/103 kB                                            Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/surefire/common-java5/3.5.2/common-java5-3.5.2.jar (18 kB at 732 kB/s)
      Progress (2): 49/189 kB | 28/103 kBProgress (2): 49/189 kB | 44/103 kBProgress (2): 49/189 kB | 61/103 kBProgress (2): 49/189 kB | 77/103 kBProgress (2): 49/189 kB | 93/103 kBProgress (2): 61/189 kB | 93/103 kBProgress (2): 61/189 kB | 103 kB   Progress (2): 77/189 kB | 103 kBProgress (2): 93/189 kB | 103 kBProgress (2): 110/189 kB | 103 kBProgress (3): 110/189 kB | 103 kB | 7.7 kBProgress (3): 126/189 kB | 103 kB | 7.7 kBProgress (3): 142/189 kB | 103 kB | 7.7 kBProgress (3): 159/189 kB | 103 kB | 7.7 kBProgress (3): 175/189 kB | 103 kB | 7.7 kBProgress (3): 189 kB | 103 kB | 7.7 kB                                          Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-commons/1.9.3/junit-platform-commons-1.9.3.jar (103 kB at 3.2 MB/s)
      Downloaded from central: https://repo.maven.apache.org/maven2/org/opentest4j/opentest4j/1.2.0/opentest4j-1.2.0.jar (7.7 kB at 239 kB/s)
      Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-engine/1.9.3/junit-platform-engine-1.9.3.jar (189 kB at 5.7 MB/s)
      Progress (1): 7.7/169 kBProgress (1): 16/169 kB Progress (1): 24/169 kBProgress (1): 40/169 kBProgress (1): 57/169 kBProgress (1): 73/169 kBProgress (1): 90/169 kBProgress (1): 106/169 kBProgress (1): 122/169 kBProgress (1): 139/169 kBProgress (1): 155/169 kBProgress (1): 169 kB                        Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.9.3/junit-platform-launcher-1.9.3.jar (169 kB at 2.3 MB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.11.4/junit-platform-launcher-1.11.4.pom
      Progress (1): 977 BProgress (1): 3.0 kB                    Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.11.4/junit-platform-launcher-1.11.4.pom (3.0 kB at 78 kB/s)
      Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.11.4/junit-platform-launcher-1.11.4.jar
      Progress (1): 7.4/189 kBProgress (1): 7.7/189 kBProgress (1): 24/189 kB Progress (1): 40/189 kBProgress (1): 57/189 kBProgress (1): 73/189 kBProgress (1): 90/189 kBProgress (1): 106/189 kBProgress (1): 122/189 kBProgress (1): 139/189 kBProgress (1): 155/189 kBProgress (1): 172/189 kBProgress (1): 188/189 kBProgress (1): 189 kB                        Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.11.4/junit-platform-launcher-1.11.4.jar (189 kB at 2.4 MB/s)
      [INFO] 
      [INFO] -------------------------------------------------------
      [INFO]  T E S T S
      [INFO] -------------------------------------------------------
      [INFO] Running com.tokenvault.WalletControllerTest
      23:14:01.119 [main] INFO org.springframework.test.context.support.AnnotationConfigContextLoaderUtils -- Could not detect default configuration classes for test class [com.tokenvault.WalletControllerTest]: WalletControllerTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
      23:14:01.204 [main] INFO org.springframework.boot.test.context.SpringBootTestContextBootstrapper -- Found @SpringBootConfiguration com.tokenvault.TokenVaultApplication for test class com.tokenvault.WalletControllerTest
      
        .   ____          _            __ _ _
       /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
      ( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
       \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
        '  |____| .__|_| |_|_| |_\__, | / / / /
       =========|_|==============|___/=/_/_/_/
      
       :: Spring Boot ::                (v3.4.1)
      
      2026-12-28T23:14:01.525+05:30  INFO 19932 --- [token-vault] [           main] com.tokenvault.WalletControllerTest      : Starting WalletControllerTest using Java 21.0.12 with PID 19932 (started by jmandadi in C:\personal\learning\TokenVault)
      2026-12-28T23:14:01.526+05:30  INFO 19932 --- [token-vault] [           main] com.tokenvault.WalletControllerTest      : No active profile set, falling back to 1 default profile: "default"
      2026-12-28T23:14:02.483+05:30  INFO 19932 --- [token-vault] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
      2026-12-28T23:14:02.483+05:30  INFO 19932 --- [token-vault] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
      2026-12-28T23:14:02.484+05:30  INFO 19932 --- [token-vault] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 1 ms
      2026-12-28T23:14:02.501+05:30  INFO 19932 --- [token-vault] [           main] com.tokenvault.WalletControllerTest      : Started WalletControllerTest in 1.184 seconds (process running for 1.859)
      Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build what is described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html#0.3
      Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
      WARNING: A Java agent has been loaded dynamically (C:\Users\jmandadi\.m2\repository\net\bytebuddy\byte-buddy-agent\1.15.11\byte-buddy-agent-1.15.11.jar)
      WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
      WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
      WARNING: Dynamic loading of agents will be disallowed by default in a future release
      [INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.279 s -- in com.tokenvault.WalletControllerTest
      [INFO] 
      [INFO] Results:
      [INFO] 
      [INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
      [INFO] 
      [INFO] ------------------------------------------------------------------------
      [INFO] BUILD SUCCESS
      [INFO] ------------------------------------------------------------------------
      [INFO] Total time:  24.096 s
      [INFO] Finished at: 2026-12-28T23:14:03+05:30
      [INFO] ------------------------------------------------------------------------
    </command>
  </command_results>

  <directory_tree>
  ├── .idea/
  │   ├── codeStyles/
  │   │   └── codeStyleConfig.xml
  │   ├── .gitignore
  │   ├── misc.xml
  │   ├── modules.xml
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
  │   │   │           │   ├── InMemoryReservationRepository.java
  │   │   │           │   ├── InMemoryWalletRepository.java
  │   │   │           │   ├── ReservationRepository.java
  │   │   │           │   └── WalletRepository.java
  │   │   │           ├── service/
  │   │   │           │   └── WalletService.java
  │   │   │           └── TokenVaultApplication.java
  │   │   └── resources/
  │   │       └── application.yml
  │   └── test/
  │       └── java/
  │           └── com/
  │               └── tokenvault/
  │                   └── WalletControllerTest.java
  ├── .gitignore
  ├── description.md
  └── pom.xml
  </directory_tree>
</execution_report>
