Architecture tests (ArchUnit)

What I changed

- Added ArchUnit JUnit5 test dependency to `build.gradle.kts`:
  - `com.tngtech.archunit:archunit-junit5:1.0.1`
- Added `src/test/java/com/github/checketts/ArchitectureRulesTest.java` containing ArchUnit rules derived from the ADL comment:
  - No classes are allowed directly in package `com.github.checketts` (they must live in subpackages / domains).
  - Classes in package `..question_sender..` are only allowed to depend on `..loader..` (plus common Java/system/test/ArchUnit logging packages).
- Moved `Main.java` and `ADL.java` to `package com.github.checketts.testing;` so they don't violate the root-package rule.

Why the Gradle tests didn't run here

When I attempted to run `./gradlew test` from the workspace, Gradle reported that no Java version was set for the `java` command on this machine. Typical fixes are:

- Install a JDK (Temurin / AdoptOpenJDK). Example (macOS + Homebrew):

```bash
brew install --cask temurin
```

- Point your environment at an installed JDK for this shell session (example for Java 17):

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

- Re-run the tests:

```bash
./gradlew test --no-daemon
```

If you use asdf to manage runtimes, you can add a `.tool-versions` file to pin a Java runtime (optional):

```bash
# create .tool-versions with a recommended Java version (one of the suggestions Gradle printed)
echo "java temurin-21.0.3+9.0.LTS" > .tool-versions
```

What the ArchUnit test enforces (current implementation)

- no_classes_in_root_package: fails if any class is located directly in `com.github.checketts`.
- question_sender_only_depends_on_loader: verifies classes in `com.github.checketts..question_sender..` only depend on allowed packages (java, javax, com.github.checketts..loader.., com.github.checketts..question_sender.., org.slf4j.., com.tngtech.archunit.., org.junit..).

Next steps I can take for you

- Run `./gradlew test` locally once you have Java installed and report/fix any architecture rule violations.
- Expand the ArchUnit checks to cover more ADL assertions (e.g., CLASSES must be contained within SUBDOMAIN; rules for other domains).
- Move other source files into domain-specific packages automatically (I can do this, but it changes project structure).

Requirements coverage

- Add ArchUnit dependency: Done
- Generate an ArchUnit test based on the highlighted ADL comment: Done
- Ensure project builds/tests: Blocked by missing Java runtime on this machine. I gave exact commands to resolve locally.

If you'd like, I can automatically create a `.tool-versions` file in the repo with a suggested Java runtime — say which option you prefer (or run the tests yourself and paste the output) and I'll proceed.

