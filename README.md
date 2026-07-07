# Selenium Java UI Regression Framework

A UI regression-test framework built with **Selenium WebDriver 4**, **TestNG**, and
**Maven** (Java 17), following the **Page Object Model**. It exercises a range of real
browser interactions — form login, dropdowns, explicit waits, JavaScript alerts, and
dynamic DOM changes — and runs headless and in parallel, with CI on both **GitHub
Actions** and **Jenkins**.

The suite targets [the-internet](https://the-internet.herokuapp.com), a stable site
built for UI-automation practice, so it runs anywhere with no setup.

## Highlights

- **Page Object Model** — one class per page (`LoginPage`, `DropdownPage`,
  `DynamicLoadingPage`, `JavaScriptAlertsPage`, `AddRemoveElementsPage`) over a shared
  `BasePage` that centralizes explicit-wait helpers.
- **Thread-safe parallel execution** — `DriverFactory` holds a `ThreadLocal<WebDriver>`,
  and TestNG runs methods in parallel (`thread-count=3`).
- **Explicit waits everywhere** (`WebDriverWait` + `ExpectedConditions`) — no `Thread.sleep`.
- **Automatic driver management** via Selenium Manager (no manual chromedriver).
- **Diverse coverage** — positive/negative login + logout, dropdown selection, dynamic
  loading, JS alert/confirm/prompt handling, and add/remove DOM elements.
- **Environment-driven config** — `config.properties` with `-DbaseUrl=` / `-Dheadless=`
  overrides.
- **CI-ready** — TestNG groups (`smoke`, `regression`), GitHub Actions workflow, and a
  parameterized Jenkinsfile.

## Tech stack

| Concern        | Tool                          |
| -------------- | ----------------------------- |
| Language       | Java 17                       |
| Browser driver | Selenium WebDriver 4 (Selenium Manager) |
| Test runner    | TestNG 7                      |
| Build          | Maven                         |
| CI             | GitHub Actions + Jenkins      |

## Project structure

```
selenium-java-framework/
├── pom.xml
├── testng.xml                 # full regression suite (parallel)
├── testng-smoke.xml           # smoke-only suite
├── Jenkinsfile
├── .github/workflows/ci.yml
└── src/
    ├── main/java/com/rajat/selenium/
    │   ├── config/ConfigManager.java
    │   ├── driver/DriverFactory.java        # ThreadLocal WebDriver
    │   └── pages/{BasePage,LoginPage,SecureAreaPage,DropdownPage,
    │               DynamicLoadingPage,JavaScriptAlertsPage,AddRemoveElementsPage}.java
    └── test/
        ├── java/com/rajat/selenium/
        │   ├── base/BaseTest.java
        │   └── tests/{Login,Dropdown,DynamicLoading,JavaScriptAlerts,AddRemoveElements}Tests.java
        └── resources/config.properties
```

## Running the tests

```bash
# Full regression suite (headless, parallel)
mvn test

# Smoke suite only
mvn test -Dsuite=testng-smoke.xml

# Watch the browser
mvn test -Dheadless=false

# Point at a different environment
mvn test -DbaseUrl=https://your-env.example.com
```

Reports are written to `target/surefire-reports/`.

## Test coverage

| Area            | Scenarios                                                        |
| --------------- | ---------------------------------------------------------------- |
| Login           | valid login reaches secure area; invalid rejected; logout works  |
| Dropdown        | select option by visible text and verify selection               |
| Dynamic loading | explicit wait for an element rendered after a delay              |
| JS alerts       | accept alert; dismiss confirm; enter prompt text                |
| DOM elements    | add N elements; delete removes one                              |

## CI

- **GitHub Actions** provisions Chrome and runs `mvn test` on every push/PR, uploading
  the Surefire reports.
- **Jenkins** (`Jenkinsfile`) provides a parameterized pipeline (URL + suite) with JUnit
  result publishing — a realistic CI/CD quality gate.
