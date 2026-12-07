# Installation Guide — Java Application Using Gradle

## Prerequisites
- **Java Development Kit (JDK)**: Java 21 LTS (`java -version` should report `21.x`)
- **Gradle**: `8.14.3` (only needed once if `gradle/wrapper/gradle-wrapper.jar` is not yet bootstrapped locally; CI workflow bootstraps automatically)
- **Git**: `>= 2.30`

## Setup Steps
1. Navigate to the project directory:
   ```bash
   cd 03-DevOps_JavaGradle
   ```
2. Verify JDK 21:
   ```bash
   java -version
   javac -version
   ```
3. Bootstrap the Gradle wrapper JAR (one-time if not present):
   ```bash
   gradle wrapper --gradle-version 8.14.3
   ```
4. Grant execute permissions on POSIX systems:
   ```bash
   chmod +x gradlew
   ```
