# Upgrade Plan: calculadora-ir-testes (20260428212044)

- **Generated**: 2026-04-28 21:20:44
- **HEAD Branch**: N/A
- **HEAD Commit ID**: N/A

## Available Tools

- Installed JDKs:
  - Java 17.0.8 at C:\Program Files\Java\jdk-17\bin
  - Java 17.0.16 at C:\Program Files\Microsoft\jdk-17.0.16.8-hotspot\bin
  - Java 23.0.2 at C:\Users\hardl\.jdks\openjdk-23.0.2\bin
- Target JDK:
  - Java 21.x — <TO_BE_INSTALLED> (required for final runtime validation)
- Maven:
  - No Maven installation detected — <TO_BE_INSTALLED> (required for build execution)
- Wrapper:
  - No Maven wrapper found in project root

## Guidelines

- Upgrade the Java runtime configuration from Java 17 to the latest LTS version.
- Keep the change minimal: update compiler/runtime configuration only.
- Preserve existing test and project behavior.

## Options

- Working branch: appmod/java-upgrade-20260428212044
- Run tests before and after the upgrade: true

## Upgrade Goals

- Upgrade Java from 17 to 21.

### Technology Stack

| Technology/Dependency | Current | Min Compatible | Why Incompatible |
| --------------------- | ------- | -------------- | ---------------- |
| Java runtime target | 17 | 21 | User requested latest LTS |
| Maven | not installed | 3.9+ | Required to execute build and support Java 21 |
| maven-compiler-plugin | implicit current | 3.11+ | Required for Java 21 compilation |
| maven-surefire-plugin | 3.2.5 | 3.1.0 | Already compatible with Java 21 |
| JUnit Jupiter | 5.10.2 | 5.10.2 | Compatible with Java 21 |

### Derived Upgrades

- Upgrade runtime configuration from 17 to 21 because Java 21 is the latest active LTS and matches the user request.
- Install Maven because no build tool was detected in the current environment.
- Preserve existing dependency versions, as the current test stack is already compatible with Java 21.

## Upgrade Steps

- Step 1: Setup Environment
  - Rationale: Provision the missing build environment before baseline or upgrade validation.
  - Changes to Make:
    - Install Java 21 using the installer tool.
    - Install Maven using the installer tool.
    - Verify that `java -version` reports Java 21 and `mvn -version` is available.
  - Verification:
    - Command: `mvn -version` and `java -version`
    - Expected: Maven executable available and Java 21 installed.

- Step 2: Setup Baseline
  - Rationale: Establish the existing build and test baseline before changing project configuration.
  - Changes to Make:
    - Run `mvn clean test-compile` with the current Java 17 configuration.
    - Run `mvn clean test` with the current Java 17 configuration.
  - Verification:
    - Command: `mvn clean test`
    - Expected: Current project compiles and tests pass on Java 17.

- Step 3: Upgrade Java target
  - Rationale: Apply the requested Java upgrade and verify compatibility under Java 21.
  - Changes to Make:
    - Update `pom.xml` compiler properties from 17 to 21.
    - Run `mvn clean test-compile` with Java 21.
    - Run `mvn clean test` with Java 21.
  - Verification:
    - Command: `mvn clean test`
    - Expected: Project compiles and tests pass with Java 21.

- Step 4: Final Validation
  - Rationale: Confirm the upgrade achieved the requested goal and leave the workspace in a clean validated state.
  - Changes to Make:
    - Validate the final build and test status.
    - Confirm there are no placeholder or template artifacts in generated files.
  - Verification:
    - Command: `mvn clean test`
    - Expected: Full build and tests pass with Java 21.

## Plan Review

- The upgrade is intentionally scoped to the Java runtime/compiler configuration only.
- No git repository is available, so changes will not be version-controlled by this workflow.
- Environment provisioning is the main risk because Maven is missing; once Maven and Java 21 are installed, the upgrade should be straightforward.
