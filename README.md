# CareFlow
A web-based hospital management and appointment booking system

![CareFlow CI](https://github.com/MuayadSarsour/CareFlow/actions/workflows/ci.yml/badge.svg)

**Team:** Vertex Team · **Stack:** Java 21, Spring Boot 4, Spring Data JPA, Thymeleaf, MySQL, Maven

---

## CI/CD Pipeline

### Pipeline overview

The pipeline is a GitHub Actions workflow in `.github/workflows/ci.yml`. It checks every change automatically in ordered jobs. The jobs are linked with `needs`, so a job only starts when the job before it has passed. A red pipeline means the change must be fixed before it is merged into `main` (**keep main green**).

```mermaid
flowchart LR
    A[Push or Pull Request] --> B[1. Code style<br/>Checkstyle]
    B --> C[2. Tests + coverage<br/>JUnit, Mockito, JaCoCo]
    C --> D[3. Build JAR<br/>Maven package]
    D --> E[4. Discord alert<br/>optional]
```

| Setting | Value |
|---|---|
| Triggers | `push` to `main` or `develop`, `pull_request` to `main`, and manual run (`workflow_dispatch`) |
| Runner | `ubuntu-latest` |
| Java | Temurin JDK 21 |
| Build tool | Maven wrapper (`./mvnw`) |
| Cache | Maven dependencies are cached by `actions/setup-java` (`cache: maven`) |
| Concurrency | A new push to the same branch cancels the older run |

### Stage descriptions

| # | Job | What it does | The job fails when | Output (artifact) |
|---|---|---|---|---|
| 1 | **Code style** | Runs Checkstyle (`./mvnw checkstyle:check`) with the team rules in `config/checkstyle/checkstyle.xml`: unused or star imports, naming, missing braces, empty catch blocks, long lines and more | A rule with severity `error` is broken (rules with severity `warning`, like tabs, are only reported) | `checkstyle-report` |
| 2 | **Tests + coverage** | Runs all JUnit 5 tests (`./mvnw verify`). The JaCoCo plugin measures coverage, creates the report and checks the minimum | A test fails, or line coverage is below **70%** | `test-results`, `coverage-report` (HTML) |
| 3 | **Build JAR** | Packages the Spring Boot application (`./mvnw package -DskipTests`) | The code does not compile or package | `careflow-jar` |
| 4 | **Discord alert** | Sends the result of the run to a Discord channel | Never blocks the pipeline; skipped when no webhook secret is set | – |

The number of tests and the coverage percentage are written to the **summary page** of every run.

**Tests in the project (33):**

| Test class | What it checks |
|---|---|
| `AppointmentServiceTest` | Booking rules: doctor and patient must exist, doctor must be active, no booking in the past, no double booking at the same time, status updates |
| `DoctorServiceTest` | Add, list, search, update and deactivate doctors |
| `PatientServiceTest` | Add, list, update and delete patients, and the "not found" errors |
| `DoctorTest`, `PatientTest`, `AppointmentTest` | Entity defaults (a new doctor is active, a new appointment is scheduled) and getters/setters |
| `CareflowApplicationTests` | The whole Spring application starts (uses an in-memory H2 database) |

### How to run locally

You need **JDK 21**. Maven is downloaded by the wrapper. On Windows use `mvnw.cmd` instead of `./mvnw`.

```bash
# 1. Code style
./mvnw checkstyle:check

# 2. Tests + coverage report + 70% check
./mvnw verify

# 3. Build the JAR (without running the tests again)
./mvnw package -DskipTests
```

| Report | Location |
|---|---|
| Checkstyle | `target/checkstyle-result.xml` |
| Test results | `target/surefire-reports/` |
| Coverage (open in a browser) | `target/site/jacoco/index.html` |
| JAR | `target/careflow-0.0.1-SNAPSHOT.jar` |

### Secrets setup guide

**Golden rule: no password or key is ever written in the code.** Secrets are saved in GitHub and read by the workflow as `${{ secrets.NAME }}`.

The pipeline needs **no secrets to pass**: the tests use an in-memory H2 database, so no MySQL password is needed in CI. One optional secret is used:

| Secret | Used for | Required? |
|---|---|---|
| `DISCORD_WEBHOOK` | Sends the pipeline result to the team's Discord channel | No |

**How to add a secret:**
1. In GitHub open the repository → **Settings** → **Secrets and variables** → **Actions**
2. Click **New repository secret**
3. Enter the name (for example `DISCORD_WEBHOOK`) and the value, then click **Add secret**

**How to get the Discord webhook URL:** in Discord open the server → **Server Settings** → **Integrations** → **Webhooks** → **New Webhook** → choose the channel → **Copy Webhook URL**.

**When the app connects to MySQL:** keep the password out of `application.properties`. Write `spring.datasource.password=${DB_PASSWORD}` and save `DB_PASSWORD` as a secret (and as an environment variable on your own computer).

---

## Results

All successful runs on `main`: [Actions → CareFlow CI](https://github.com/MuayadSarsour/CareFlow/actions/workflows/ci.yml?query=branch%3Amain+is%3Asuccess)

**Successful pipeline**

![Successful pipeline](docs/ci-pipeline-success.png)

**Test results**

![Test results](docs/ci-test-results.png)

**Code coverage report**

![Code coverage](docs/ci-coverage-report.png)
