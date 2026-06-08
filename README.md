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
│   ├── config        # base URL resolution + resource endpoints
│   ├── models        # request/response POJOs (@JsonProperty maps the contract)
│   ├── builders      # dynamic body builders (Datafaker)
│   ├── interactions  # low-level HTTP calls (Get, Post, Put, Patch, Delete)
│   ├── tasks         # business-level actions (authenticate, create category, ...)
│   ├── questions     # reads over the last response (status, body, list, field)
│   ├── support       # Json serializer + actor-memory keys
│   ├── stepdefinitions
│   └── runners       # Cucumber JUnit 5 suite
└── resources/
    ├── features      # .feature files (Gherkin, English, Scenario Outline + Examples)
    └── serenity.conf # configuration (parameterized base URL)
```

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

## Running the backend under test

The tests need `GestionFinancieraFabrica` reachable at the configured base URL.
The backend is a Spring Boot (Maven) app that uses **PostgreSQL** and reads the
DB connection from environment variables.

```bash
# From the GestionFinancieraFabrica project directory:
export DB_URL="jdbc:postgresql://localhost:5432/finanzas"
export DB_USERNAME="postgres"
export DB_PASSWORD="postgres"

./mvnw spring-boot:run
# App starts on http://localhost:8080

# Quick check:
curl http://localhost:8080/actuator/health   # -> {"status":"UP"}
```

> Authentication is handled automatically by the tests: each scenario registers
> a fresh, randomly-generated user and logs in to obtain a JWT, which is reused
> for the remaining (authenticated) requests. No seeded data is required.

## Running the tests

```bash
# Run the whole suite and aggregate the Serenity report
./gradlew clean test

# Generate / aggregate the Serenity HTML report on its own
./gradlew aggregate
# Report: target/site/serenity/index.html
```

### Running a subset by tags

Cucumber tag expressions are forwarded to the test JVM:

```bash
./gradlew test -Dcucumber.filter.tags="@happy-path"
./gradlew test -Dcucumber.filter.tags="@negative"
./gradlew test -Dcucumber.filter.tags="@category and not @negative"
./gradlew test -Dcucumber.filter.tags="@smoke"
```

Available tags: `@smoke`, `@happy-path`, `@negative`, and one per resource
(`@category`, `@transaction`, `@budget`, `@balance`, `@recommendation`,
`@report`, `@auth`, `@security`), plus refinements like `@validation`,
`@not-found`, `@unauthorized`.

## Coverage

Every feature is written as a **`Scenario Outline` with an `Examples` table**
(data-driven). Request bodies are generated dynamically at runtime (Datafaker +
Jackson); the Examples tables drive the business values (type, amount, duration,
base name, expected status).

Happy paths:

| Resource | Scenarios |
| --- | --- |
| Category | create, retrieve by id, list, update, delete |
| Transaction | register, list, monthly expense summary |
| Budget | create, list, update, delete, comparison |
| Balance | current month, by period |
| Recommendation | get recommendations |
| SpendingReport | current month, comparative |

Negative / edge cases:

| Area | Scenarios | Expected |
| --- | --- | --- |
| Auth | invalid login | 401 |
| Auth | registration with invalid password | 400 |
| Category | non-existent id | 404 |
| Category | blank name | 400 |
| Transaction | invalid type | 400 |
| Transaction | non-existent category | 404 |
| Budget | delete non-existent | 404 |
| Budget | duplicate active budget | 400 |
| Security | protected resource without token | 403 |

## How it works (Screenplay)

- The **actor** has the `CallAnApi` ability pointing at the configured base URL.
- **Tasks** express business actions (`Authenticate`, `CreateCategory`,
  `CreateTransaction`, ...) and reuse the **interactions** (`Post`, `Get`, ...),
  which serialize POJOs to JSON and attach the `Authorization: Bearer <token>`.
- **Questions** read the last response (status code, a field, a list).
- The JWT and created ids/names are kept in the actor's memory and reused across
  steps within a scenario.
