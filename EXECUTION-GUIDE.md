# Execution Guide — Java Application Using Gradle

## 1. Run Build, Unit Tests & Custom Tasks with Gradle Wrapper
Linux / macOS:
```bash
./gradlew clean build verifyAll --no-daemon
```
Windows PowerShell:
```powershell
.\gradlew.bat clean build verifyAll --no-daemon
```

## 2. Run the Application
Via Gradle `application` plugin:
```bash
./gradlew run --args="--demo"
./gradlew run --args="--validate-config production 8080 3 5000"
```
Via packaged executable JAR:
```bash
java -jar build/libs/servicepulse-gradle-1.0.0.jar --demo
java -jar build/libs/servicepulse-gradle-1.0.0.jar --version
java -jar build/libs/servicepulse-gradle-1.0.0.jar --validate-config staging 8080 2 2500
```

## Expected Output (`--demo`)
```text
============================================================
ServicePulse Metrics & Config Engine v1.0.0
============================================================
 - api-gateway        [production] 1420 ms | SUCCESS
 - auth-service       [production] 1890 ms | SUCCESS
 - billing-worker     [staging   ] 2310 ms | SUCCESS
 - search-indexer     [staging   ] 3150 ms | FAILED
 - notification-svc   [production] 1120 ms | SUCCESS
------------------------------------------------------------
Runs: 5 (Passed: 4, Failed: 1) | Success Rate: 80.00% | Avg Duration: 1978.0 ms | Max: 3150 ms | Grade: DEGRADED
Config Gate: [PASS] production:8080 (replicas=3, timeout=5000ms)
```
