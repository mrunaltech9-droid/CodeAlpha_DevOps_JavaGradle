# Testing Report — Java Application Using Gradle

## Test Environment
- **OS**: Windows 11 (amd64)
- **JDK**: OpenJDK 21.0.13 LTS (Eclipse Temurin)
- **Gradle Distribution Cached**: Gradle 8.14.3 (`GradleMain --version` verified)

## 1. Successfully Tested (Locally Verified)
- **Gradle Wrapper JAR & Scripts**:
  - Restored official Gradle 8.14.3 `gradle/wrapper/gradle-wrapper.jar` (43,764 bytes) from the cached Gradle 8.14.3 distribution (`lib/plugins/gradle-wrapper-main-8.14.3.jar`).
  - Verified archive structure via `jar tf gradle/wrapper/gradle-wrapper.jar` (`org.gradle.wrapper.GradleWrapperMain`, etc.).
  - Verified `GradleWrapperMain --version` reads `gradle/wrapper/gradle-wrapper.properties` and targets `https://services.gradle.org/distributions/gradle-8.14.3-bin.zip`.
  - Hardened `gradlew` (`dirname -- "$0"`) and `gradlew.bat` (`%APP_HOME%gradle\wrapper\gradle-wrapper.jar`).
- **Java 21 Compilation & JAR Packaging (`javac --release 21` + `jar --create`)** — **PASSED** (Exit Code `0`).
- **Application CLI Execution (`java -jar servicepulse-gradle-1.0.0.jar`)**:
  - `--demo`: **PASSED** (`Runs: 5 (Passed: 4, Failed: 1) | Success Rate: 80.00% | Grade: DEGRADED`)
  - `--version`: **PASSED** (`ServicePulse Gradle CLI v1.0.0`)
  - `--validate-config production 8080 3 5000`: **PASSED** (`[PASS] Config valid`)
- **Java Unit Tests (`MetricsAnalyzerTest`, `ConfigValidatorTest`, `AppTest`)** — **PASSED** (`8/8` test methods passed, `0` failed) via JDK 21 test harness.

## 2. Implemented But Untested Locally
- `./gradlew clean build` and `./gradlew test` end-to-end execution via Gradle daemon/JUnit Platform launcher.
- Custom Gradle tasks (`printProjectInfo`, `runDemo`, `verifyAll`) executed via Gradle task graph.
- `.github/workflows/ci-gradle.yml` execution on GitHub Actions runners.

## 3. Blocked By External Requirements / Sandbox Constraints
- **Batch Script Execution**: Windows sandbox blocks `.bat` files (`gradlew.bat` -> `Access is denied`).
- **Offline Sandbox DNS**: `GradleWrapperMain` cannot download `gradle-8.14.3-bin.zip` (`UnknownHostException: services.gradle.org`).
- **Gradle Single-Use Daemon TCP**: Sandbox blocks localhost `127.0.0.1` TCP client connections (`Could not connect to the Gradle daemon`), preventing `GradleMain` from completing `build` / `test` inside the sandbox.
- **GitHub Actions**: Not triggered because the repository has not yet been pushed to GitHub.

## Recorded Evidence
- `../Evidence/03-DevOps_JavaGradle/gradle-wrapper-verification.txt`
- `../Evidence/03-DevOps_JavaGradle/java-build-and-run-output.txt`
- `../Evidence/03-DevOps_JavaGradle/unit-test-execution-output.txt`
