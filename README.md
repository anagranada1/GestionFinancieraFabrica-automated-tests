# GestionFinancieraFabrica — API Tests

Automated **backend (REST) acceptance tests** for the `GestionFinancieraFabrica`
Spring Boot application, built with the **Screenplay pattern** using
**Serenity BDD + Cucumber 7** on **Java 17 / Gradle**.

This is a standalone project. It lives **outside** the application under test and
talks to it only over HTTP, so it can run against any environment by changing a
single configuration value.

## Tech stack

- Java 17 + Gradle (with Gradle Wrapper)
- Serenity BDD — Screenplay for REST (`serenity-screenplay-rest`, `serenity-ensure`)
- Cucumber 7 on the JUnit 5 Platform
- Datafaker + Jackson for dynamic request bodies
- No UI / WebDriver dependencies

## Project layout

```
src/test/
├── java/com/finanzas/apitests/
│   ├── models        # request/response POJOs
│   ├── builders      # dynamic body builders (Datafaker)
│   ├── interactions  # low-level HTTP calls (Get, Post, Put, Patch, Delete)
│   ├── tasks         # business-level actions (login, create transaction, ...)
│   ├── questions     # reads over the last response (status, body, headers)
│   ├── stepdefinitions
│   └── runners       # Cucumber JUnit 5 suite
└── resources/
    ├── features      # .feature files (Gherkin, English)
    └── serenity.conf # configuration (parameterized base URL)
```

> The package folders for models/builders/interactions/tasks/questions are added
> as the corresponding stages are implemented.

## Configuring the base URL

The base URL is **never hard-coded**. It is resolved from `serenity.conf` and can
be overridden, highest precedence first:

| Method | Example |
| ------ | ------- |
| System property | `./gradlew test -Drestapi.baseurl=http://localhost:8080` |
| Environment variable | `RESTAPI_BASEURL=http://localhost:8080 ./gradlew test` |
| Environment block | `./gradlew test -Denvironment=docker` |

Default environment is `local` → `http://localhost:8080` (the backend's default
port, see its `application.yaml`).

## Running

```bash
# Compile and run the (currently empty) suite
./gradlew clean test

# Generate / aggregate the Serenity HTML report
./gradlew aggregate
# Report: target/site/serenity/index.html
```

## Running the backend under test

The tests expect `GestionFinancieraFabrica` to be reachable at the configured
base URL. From the backend project:

```bash
# Requires a running PostgreSQL and the DB_URL/DB_USERNAME/DB_PASSWORD env vars
./mvnw spring-boot:run
# App starts on http://localhost:8080
```

## Status

- **Stage 1 — done:** project skeleton, Gradle build, Serenity plugin, empty
  Cucumber suite, parameterized base URL.
