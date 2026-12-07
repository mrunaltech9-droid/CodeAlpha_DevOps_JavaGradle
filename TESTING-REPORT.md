# Testing Report — Java Application Using Gradle

## Test Environment
- **OS**: Windows 11 (amd64)
- **JDK**: OpenJDK 21.0.13 LTS (Eclipse Temurin)
- **Gradle Distribution Inspected**: Gradle 8.14.3 (`gradle --version` verified)

## Executed Checks & Actual Results
1. **Java 21 Compilation & JAR Packaging (`javac --release 21` + `jar --create`)**
   - Status: **PASSED** (Exit Code `0`)
   - Compiled all 5 production Java classes cleanly and built `servicepulse-gradle-1.0.0.jar`.
2. **Application Runtime Verification (`java -jar servicepulse-gradle-1.0.0.jar`)**
   - `--demo`: **PASSED** (`Runs: 5 (Passed: 4, Failed: 1) | Success Rate: 80.00% | Grade: DEGRADED`)
   - `--version`: **PASSED** (`ServicePulse Gradle CLI v1.0.0`)
   - `--validate-config production 8080 3 5000`: **PASSED** (`[PASS] Config valid`)
3. **Unit Tests Execution (`MetricsAnalyzerTest`, `ConfigValidatorTest`, `AppTest`)**
   - Status: **PASSED** (`8/8` test methods passed, `0` failed) via JDK 21 test harness execution against the exact JUnit 5 test classes in `src/test/java`.

## Environment Limitation for Gradle Daemon
- Running `GradleMain build` / `wrapper` inside this sandbox hit `Could not connect to the Gradle daemon` because Gradle 8+ forks a single-use daemon that communicates over `127.0.0.1` TCP sockets, which the sandbox blocks (`EACCES`).
- On any standard developer workstation or GitHub Actions runner, run `gradle wrapper --gradle-version 8.14.3` (once if `gradle-wrapper.jar` is absent) and `./gradlew clean build verifyAll`.

## Recorded Evidence
- `../Evidence/03-DevOps_JavaGradle/java-build-and-run-output.txt`
- `../Evidence/03-DevOps_JavaGradle/unit-test-execution-output.txt`
