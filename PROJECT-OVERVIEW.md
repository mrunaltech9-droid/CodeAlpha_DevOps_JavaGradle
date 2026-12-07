# Project Overview — Java Application Using Gradle

## Objective
Build a clean, testable Java 21 application managed by Gradle with custom lifecycle tasks, JUnit 5 unit tests, Gradle Wrapper configuration, and automated GitHub Actions CI.

## Problem Being Solved
Ad-hoc `javac` commands do not scale across teams or CI runners. Gradle standardizes dependency resolution, compilation, unit testing, artifact packaging, and repeatable builds across developer laptops and GitHub Actions.

## Technology Stack
- **Language**: Java 21 (Eclipse Temurin LTS)
- **Build Tool**: Gradle 8.14.3 (`java` and `application` plugins)
- **Testing**: JUnit 5 (`org.junit.jupiter:junit-jupiter` 5.11.4 via JUnit BOM)
- **CI/CD**: GitHub Actions (`actions/checkout@v4`, `actions/setup-java@v4`, `gradle/actions/setup-gradle@v4`)

## Architecture
- `com.devops.servicepulse.model`: Immutable Java `record` types (`DeploymentRecord`, `PipelineMetrics`) with constructor validation.
- `com.devops.servicepulse.service`: Stateless domain services (`MetricsAnalyzer`, `ConfigValidator`).
- `com.devops.servicepulse.App`: CLI entrypoint separating `execute(args, PrintStream, PrintStream)` from `System.exit` for clean unit testability.

## Future Improvements
- Add JaCoCo code coverage thresholds (`jacocoTestCoverageVerification`) and Checkstyle/Spotless formatting gates.
- Publish versioned JAR packages to GitHub Packages or an internal Nexus/Artifactory repository.
