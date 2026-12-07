# Demonstration Script — Java Application Using Gradle

## 1. Project & Build Configuration Walkthrough (1 minute)
- Show `settings.gradle`, `build.gradle` (Java 21 toolchain, JUnit 5 BOM, custom tasks `printProjectInfo`, `runDemo`, `verifyAll`), and `gradle/wrapper/gradle-wrapper.properties`.

## 2. Source & Unit Test Structure (1 minute)
- Show clean separation into `model/`, `service/`, and `App.java`.
- Show `MetricsAnalyzerTest.java`, `ConfigValidatorTest.java`, and `AppTest.java`.

## 3. Build, Test & Run Demo (1.5 minutes)
```bash
./gradlew clean build verifyAll --no-daemon
java -jar build/libs/servicepulse-gradle-1.0.0.jar --demo
java -jar build/libs/servicepulse-gradle-1.0.0.jar --validate-config production 8080 3 5000
```

## 4. GitHub Actions CI Workflow (1 minute)
- Open `.github/workflows/ci-gradle.yml`.
- Explain automatic triggers (`push`, `pull_request`), JDK 21 Temurin setup, Gradle caching, test report upload, and JAR artifact upload.
