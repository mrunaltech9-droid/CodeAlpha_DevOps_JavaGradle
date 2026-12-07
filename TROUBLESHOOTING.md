# Troubleshooting Guide — Java Application Using Gradle

| Issue | Probable Cause | Resolution |
| :--- | :--- | :--- |
| `gradle/wrapper/gradle-wrapper.jar not found` | Wrapper binary JAR has not been bootstrapped yet | Run `gradle wrapper --gradle-version 8.14.3` on a host with Gradle installed (CI workflow handles this automatically). |
| `Unsupported class file major version` | `JAVA_HOME` points to JDK < 21 | Install JDK 21 (Temurin) and point `JAVA_HOME` to JDK 21, or let Gradle Toolchains auto-detect it. |
| `./gradlew: Permission denied` on Linux/macOS | Execute bit missing on `gradlew` | Run `chmod +x gradlew` (also configured in `.github/workflows/ci-gradle.yml`). |
| `Could not resolve org.junit.jupiter:junit-jupiter` | Offline environment without cached JUnit 5 artifacts | Run `./gradlew build --refresh-dependencies` with internet access to Maven Central. |
| `--validate-config` exits with code `1` | Port, replicas, timeout, or environment out of allowed bounds | Use `dev`/`staging`/`production`, port `1-65535`, replicas `1-50`, timeout `100-60000`. |
