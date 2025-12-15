# Sonar/SonarLint false positive: Spring component scan with underscore package segment

This minimal project reproduces an issue where Sonar (or SonarLint) reports a Spring bean as
not reachable by `@ComponentScan` / `@SpringBootApplication` despite being correctly autowired
at runtime.

Reproducer details:
- Base package contains an underscore segment: `de.rms_consult`
- `@SpringBootApplication` + `@ComponentScan(basePackages = "de.rms_consult")`
- `HelloService` in `de.rms_consult.feature` is injected into a controller in `de.rms_consult.demo`
- The app starts, the bean is present, and the test passes, but static analysis flags reachability.

## How to run
```
./gradlew clean test
./gradlew bootRun
# then: curl http://localhost:8080/hello -> "Hello"
```

## How to observe the false positive
- Open the project in IntelliJ IDEA with SonarLint enabled (connected mode or standalone).
- Ensure Java analyzer is recent (e.g., SonarLint 10.x) and default Java rules are active.
- Sonar will report something similar to:
  > 'HelloService' is not reachable by @ComponentScan or @SpringBootApplication.

## Control check (no warning)
- Rename packages to remove the underscore (e.g., `de.rmsconsult`), and update `@ComponentScan("de.rmsconsult")`.
- The warning should disappear while behavior remains identical.
