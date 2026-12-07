# ServicePulse — Java 21 Application with Gradle & GitHub Actions

A modular **Java 21** DevOps metrics and deployment configuration validation CLI application built with **Gradle 8.14.3**, tested with **JUnit 5**, and automated with **GitHub Actions** (`.github/workflows/ci-gradle.yml`).

## Features
- **Deployment Metrics Analyzer** (`MetricsAnalyzer`): computes run totals, success rate, mean and max deployment duration, and health grading (`HEALTHY`, `DEGRADED`, `CRITICAL`).
- **Configuration Validator** (`ConfigValidator`): validates target environment (`dev`, `staging`, `production`), port bounds (`1-65535`), replica counts (`1-50`), and timeout bounds (`100-60000 ms`).
- **CLI Modes** (`App`): `--demo`, `--validate-config <env> <port> <replicas> <timeoutMs>`, `--version`, `--help`.
- **Custom Gradle Tasks**: `printProjectInfo`, `runDemo`, `verifyAll`.
- **Automated CI/CD**: `.github/workflows/ci-gradle.yml` builds, tests, and uploads JUnit reports and JAR artifacts on every push/PR.

## Folder Structure
```text
03-DevOps_JavaGradle/
├── .github/workflows/ci-gradle.yml
├── .gitignore
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── gradle/wrapper/gradle-wrapper.properties
├── settings.gradle
├── src/
│   ├── main/java/com/devops/servicepulse/
│   │   ├── App.java
│   │   ├── model/DeploymentRecord.java
│   │   ├── model/PipelineMetrics.java
│   │   └── service/ConfigValidator.java
│   │   └── service/MetricsAnalyzer.java
│   └── test/java/com/devops/servicepulse/
│       ├── AppTest.java
│       ├── ConfigValidatorTest.java
│       └── MetricsAnalyzerTest.java
└── *.md
```

## Quick Start
```bash
# If gradle/wrapper/gradle-wrapper.jar is not yet generated locally:
gradle wrapper --gradle-version 8.14.3

./gradlew clean build verifyAll --no-daemon
java -jar build/libs/servicepulse-gradle-1.0.0.jar --demo
```
