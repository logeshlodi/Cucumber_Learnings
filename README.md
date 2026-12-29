# Cucumber Learnings

[![Verify learning scenarios](https://github.com/logeshlodi/learn-cucumber-bdd/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/logeshlodi/learn-cucumber-bdd/actions/workflows/ci.yml)
![Java 25](https://img.shields.io/badge/Java-25-blue)
![Cucumber 8.1.0](https://img.shields.io/badge/Cucumber--JVM-8.1.0-brightgreen)
![Selenium 4.55.0](https://img.shields.io/badge/Selenium-4.55.0-43B02A)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A modern, runnable learning lab for Behaviour-Driven Development (BDD) with Java and Cucumber-JVM. It favours small, deterministic examples so that `mvn verify` proves something useful locally and in CI.

## Learning objectives

By the end of the path you can:

- write readable Gherkin with Backgrounds, Rules, Outlines, tables and Doc Strings;
- bind steps with Cucumber Expressions, regular expressions and custom parameter types;
- convert tables and Doc Strings into Java objects, and compare tables;
- control set-up and clean-up with every hook kind, in a known order;
- share scenario state through dependency injection, safely in parallel;
- select scenarios with tag expressions and understand pending and undefined steps;
- build a Page Object UI suite that runs locally, on a Selenium Grid and in CI;
- explain the trade-offs of all of the above in an interview.

## Documentation

| Guide | What it covers |
| --- | --- |
| [Learning roadmap](docs/learning-roadmap.md) | The lessons in order, with an exercise for each |
| [Interview preparation](docs/interview-prep/README.md) | Beginner to advanced questions with answers, per topic |
| [How to explain this repo](docs/interview-prep/00-how-to-explain-this-repo.md) | A two-minute answer, design choices, one problem solved and follow-up questions |
| [Enterprise notes](docs/enterprise-notes.md) | Why each approach is used, when not to, and its trade-offs |
| [Setup and troubleshooting](docs/setup-and-troubleshooting.md) | Prerequisites, IntelliJ, Eclipse, VS Code, common errors |
| [Validation report](docs/validation-report.md) | What was checked, versions, risks and future improvements |
| [Changelog](CHANGELOG.md) | What changed in each modernization phase |

## Stack

- Java 25
- Cucumber-JVM 8.1.0 on the JUnit Platform
- JUnit 6.1.3 and Maven Surefire
- PicoContainer for scenario-scoped state
- Jackson 2.23.1 for typed Doc Strings and Cucumber's JSON reports
- Selenium 4.55.0 for an optional, headless UI example
- Maven Wrapper (Maven 3.10.3) with Maven Enforcer checking the Java and Maven versions

## Quick start

Prerequisites: Java 25 or newer. The build stops with a clear message on an older JDK. The Maven Wrapper is included, so Maven does not need to be installed separately.

```powershell
git clone https://github.com/logeshlodi/learn-cucumber-bdd.git
cd learn-cucumber-bdd
.\mvnw.cmd verify
```

On macOS or Linux:

```bash
./mvnw verify
```

Reports are written to `target/cucumber-reports/` and Surefire results to `target/surefire-reports/`.

## Learning path

| # | Lesson | Feature file | What to learn |
| --- | --- | --- | --- |
| 01 | Gherkin fundamentals | `01-basics/01-gherkin-basics.feature` | Features, scenarios, tags and readable Given/When/Then |
| 01 | Background and keywords | `01-basics/02-background-and-step-keywords.feature` | Shared Background steps, And, But and the `*` keyword |
| 02 | Cucumber Expressions | `02-expressions/01-cucumber-expressions.feature` | `{int}`, `{double}`, `{word}`, `{string}`, optional text, alternatives and a custom `@ParameterType` |
| 02 | Regex and custom types | `02-expressions/02-regular-expressions-and-custom-types.feature` | Anchored regex steps, a two-group `{money}` type, the anonymous `{}` parameter and `@DefaultParameterTransformer` |
| 03 | Outlines and tables | `03-data/01-scenario-outlines-and-datatables.feature` | Examples and `@DataTableType` mapping rows to a Java record |
| 03 | Data table shapes | `03-data/02-data-table-shapes-and-login.feature` | Tables as lists, lists of maps and key/value maps; tagged Examples blocks |
| 03 | Transpose and the table API | `03-data/03-transpose-and-table-api.feature` | `@Transpose`, default entry and cell transformers, the `DataTable` API, `DataTable.diff` and `assertAll` soft checks |
| 04 | Hooks and attachments | `04-hooks/01-tags-hooks-and-attachments.feature` | Named, conditional hooks and report attachments |
| 04 | Hook kinds and order | `04-hooks/02-hook-kinds-and-order.feature` | `@BeforeAll`, `@BeforeStep`, tag expressions on hooks, and Before/After order |
| 05 | Rules and Doc Strings | `05-documentation/01-rules-and-docstrings.feature` | `Rule:` blocks and typed JSON Doc Strings with `@DocStringType` |
| 05 | Doc String content types | `05-documentation/02-docstring-content-types.feature` | Plain-text Doc Strings, choosing a converter by content type, a Background inside a Rule, and XXE-safe XML parsing |
| 06 | Scenario state | `06-state/01-dependency-injection.feature` | Constructor injection and scenario-scoped state with PicoContainer |
| 07 | AI quality | `07-ai/01-responsible-ai.feature` | Deterministic BDD contracts for redaction and human review, no API key needed |
| 08 | Page Object UI lesson | `08-ui/01-page-object-login.feature` | Page Objects with a fluent API, `data-test` locators, explicit waits, a browser per scenario through PicoContainer, screenshots on failure. Runs on the live [SauceDemo](https://www.saucedemo.com/) practice shop; a bundled mirror lets CI run it offline |
| 08 | External UI sample | `08-ui/02-selenium-web-form.feature` | Selenium's hosted sample form, tagged `@external`; the live UI workflow runs it |
| 09 | Gherkin in other languages | `09-i18n/01-gherkin-en-francais.feature` | `# language: fr`, translated keywords and `io.cucumber.java.fr` annotations |
| 10 | Tag expressions and status | `10-tags-and-status/01-tag-expressions-and-status.feature` | `and`, `or`, `not` and brackets checked with Cucumber's own parser, plus a `@wip` pending step |
| 11 | Generic UI steps | `11-step-styles/01-generic-ui-steps.feature` | A reusable step library (type, click, check by `data-test` name) that drives any page with no new Java, and why it reads like a click script |
| 11 | Business-language steps | `11-step-styles/02-business-language.feature` | The same checks as goals ("a standard shopper is signed in") over Page Objects; when to use each style, and why not to mix them |
| 12 | Dashboard report | `pom.xml` profile `reports` | `./mvnw verify -Preports` turns the Cucumber JSON into an HTML dashboard: pass rates by feature, tag and step, durations, failures with screenshots, and run details such as platform and tags |
| 13 | Every common control, live | `13-ui-controls/01-form-fields.feature` to `04-browser-state.feature` | One scenario per control on live practice sites: every field of [Selenium's web form](https://www.selenium.dev/selenium/web/web-form.html) from a data table; checkboxes, drop-down, JavaScript dialogs (a Scenario Outline), context menu, keys, hover, nested frames, a new window, shadow DOM, slider, late content, controls that come and go, broken images and links, a sortable table, endless scroll, a modal, Basic auth, a login form, upload and location on [the-internet](https://the-internet.herokuapp.com); a date picker, autocomplete, custom select menu, submenu, tooltip, modal dialog and drag and drop on the [jQuery UI demos](https://jqueryui.com/); cookies, local storage and screenshots in the report. Tagged `@ui @external`, so the live UI workflow runs it |

The login lessons use an in-memory demo service with the public OrangeHRM demo pair (`Admin` / `admin123`), so they run offline. For a full Page Object UI framework, see [project-cucumber-ui-framework](https://github.com/logeshlodi/project-cucumber-ui-framework).

## Project structure

```text
src/test/
  java/io/github/logeshlodi/cucumber/
    runner/CucumberRunner.java  JUnit Platform suite that runs every feature
    steps/                    Step definitions, one class per lesson
    hooks/                    Before/After hooks, including the hook-order lesson
    support/                  Small domain classes, records and the Jackson transformers
    ui/                       BrowserType, DriverFactory, BrowserSession, UiHooks, practice server
    ui/pages/                 Page Objects for the practice shop (SauceDemo or its mirror)
  resources/
    cucumber.properties       Glue and report plugins
    features/NN-topic/        Lesson folders; NN-topic.feature files inside, numbered in learning order
    practice-site/            Local mirror of SauceDemo, for offline UI runs
docs/                         Roadmap, interview prep, enterprise notes, setup, validation report
scripts/                      Re-run failed scenarios (bash and PowerShell)
docker-compose.yml            Selenium Grid (Chrome or Firefox)
```

The feature files live under `src/test/resources/features/`, with matching Java glue under `src/test/java/io/github/logeshlodi/cucumber/`.

## Useful commands

```powershell
# Run the deterministic curriculum (default)
.\mvnw.cmd verify

# Run one topic by Cucumber tag
.\mvnw.cmd verify "-Dcucumber.filter.tags=@data"

# Run deterministic scenarios concurrently
.\mvnw.cmd verify -Pparallel

# Run every UI lesson on its live site (needs Chrome and the internet)
.\mvnw.cmd verify -Pui

# Run the Page Object lesson on the bundled mirror instead (needs Chrome, not the internet)
.\mvnw.cmd verify -Pui-local

# Run every lesson, including all UI scenarios
.\mvnw.cmd verify -Pall

# See a pending step: the @wip scenario fails on purpose until it is automated
.\mvnw.cmd test "-Dcucumber.filter.tags=@wip"

# Check that every step has glue without running anything
.\mvnw.cmd test -Pall "-Dcucumber.execution.dry-run=true"
```

`@ui` scenarios need a browser, so the default `verify` leaves them out and stays fast on any machine. Pull-request CI runs the `@ui @local` lesson on the bundled mirror, and the **Live UI lessons** workflow (`ui-smoke.yml`, manual or on pull requests that touch the UI lessons) runs every `@ui` scenario on its live site in Chrome and Firefox. The UI profiles select scenarios with JUnit Platform tags (Surefire `groups`) as well as `cucumber.filter.tags`, so a UI run counts only UI scenarios instead of reporting every other lesson as skipped. Selenium Manager manages the browser driver automatically; the test process ignores stale driver binaries on `PATH` so it can resolve a browser-matched driver.

## Enterprise practice

### UI lessons on a live site, or offline

The Page Object lesson opens the public SauceDemo practice shop (https://www.saucedemo.com/, with the demo users its sign-in page prints) by default. `@local` means a small hand-written mirror of the same pages is bundled in `src/test/resources/practice-site/`; with `cucumber.ui.site=local` (the `ui-local` profile sets it) it is served on a free localhost port by the file server built into the JDK, so it needs a browser but no internet, and CI runs it on every pull request. The same Page Objects drive both, because the mirror keeps the live site's `data-test` attributes.

```powershell
# Live site, local Chrome, headless (Selenium Manager downloads the matching driver)
.\mvnw.cmd test -Pui

# The bundled mirror, offline
.\mvnw.cmd test -Pui-local

# Watch the browser, or switch browser
.\mvnw.cmd test -Pui-local "-Dcucumber.ui.headless=false"
.\mvnw.cmd test -Pui-local "-Dcucumber.ui.browser=firefox"
```

| Setting | System property | Environment variable | Default |
| --- | --- | --- | --- |
| Browser | `cucumber.ui.browser` | `UI_BROWSER` | `chrome` (also `firefox`, `edge`) |
| Headless | `cucumber.ui.headless` | `UI_HEADLESS` | `true` |
| Selenium Grid | `cucumber.ui.remote.url` | `SELENIUM_REMOTE_URL` | blank, so the browser starts locally |
| Practice shop | `cucumber.ui.site` | `UI_SITE` | `live` (SauceDemo); `local` for the bundled mirror |

How the UI code is built, under `src/test/java/io/github/logeshlodi/cucumber/ui/`:

- `BrowserType`: one enum constant per browser (Strategy pattern).
- `DriverFactory`: reads the settings and returns a local or remote driver (Factory pattern). No implicit wait; every wait is explicit.
- `BrowserSession`: one browser per scenario, injected by PicoContainer, instead of a `static` or `ThreadLocal` driver. Parallel scenarios each get their own browser.
- `pages/LoginPage` and `pages/DashboardPage`: Page Objects whose methods return the next page, so steps read like the user journey.
- `UiHooks`: attaches a screenshot and the page URL to the Cucumber report when a scenario fails, then quits the browser.

For a full UI framework (configuration files, logging, many more page types), see [project-cucumber-ui-framework](https://github.com/logeshlodi/project-cucumber-ui-framework).

### Selenium Grid in Docker

```bash
docker compose up -d chrome                     # or: docker compose up -d firefox
./mvnw test -Pui-local -Pparallel -Dcucumber.ui.remote.url=http://localhost:4444
./mvnw test -Pui-local -Dcucumber.ui.remote.url=http://localhost:4444 -Dcucumber.ui.browser=firefox
docker compose down
```

The Grid containers use host networking so the browser can reach the bundled mirror on `localhost`. That works on Linux and in GitHub Actions; on Docker Desktop, turn on host networking in its settings first. Watch the browser at http://localhost:7900.

### Run the whole suite in a container

No local JDK needed, only Docker:

```bash
docker run --rm -v "$PWD":/work -w /work -v ~/.m2:/root/.m2 eclipse-temurin:25-jdk ./mvnw -B verify
```

### Re-run only the failed scenarios

The `rerun` plugin writes `target/cucumber-reports/rerun.txt` after every run, one `file.feature:line` per failed scenario.

```powershell
.\scripts\rerun-failed.ps1        # Windows
```

```bash
scripts/rerun-failed.sh            # macOS and Linux
```

A re-run helps you tell a real failure from a flaky one. It is not a fix: a scenario that only passes on the second try still needs its cause found.

### Reports

| Report | Path | Use |
| --- | --- | --- |
| Cucumber HTML | `target/cucumber-reports/cucumber.html` | Open in a browser; shows steps, attachments and failure screenshots |
| Cucumber JSON | `target/cucumber-reports/cucumber.json` | Input for third-party dashboards |
| JUnit XML | `target/cucumber-reports/cucumber.xml` and `target/surefire-reports/` | CI test tabs (GitHub, Jenkins, Azure DevOps) |
| Rerun list | `target/cucumber-reports/rerun.txt` | The failed scenarios, for `scripts/rerun-failed` |
| Dashboard (`-Preports`) | `target/cucumber-html-reports/overview-features.html` | Pass rates by feature, tag and step, slowest steps, failures; to share with the team |

CI uploads these as build artifacts for 14 days.

## Responsible AI lesson

The AI examples are deliberately deterministic: they teach how to express safety and quality expectations in Gherkin without putting tokens, customer data, or a live model dependency in CI. A real-model integration should be added behind a `@live-ai` tag, read credentials only from GitHub Secrets or environment variables, and run manually rather than in pull-request CI.

## Automation

- `Verify learning scenarios` runs on pushes and pull requests to `main` on Linux and Windows, caches Maven dependencies, runs `mvnw verify` (and the parallel profile on Linux), and uploads test reports.
- The same workflow runs the local UI lessons on Chrome (Linux and Windows) and on a Dockerised Selenium Grid with Chrome and Firefox.
- `Optional UI smoke test` is manual-only because it opens Selenium's hosted sample page.
- Dependabot checks Maven and GitHub Actions dependencies weekly.

## Contributing a new lesson

See [CONTRIBUTING.md](CONTRIBUTING.md). In short: one concept per feature file in the next numbered folder, thin glue, a real assertion in every `Then`, the right tags (`@ui`, `@local`, `@external`, `@wip`, `@live-ai`), and `.\mvnw.cmd verify` passing. Report security problems privately as described in [SECURITY.md](SECURITY.md).

## Future enhancements

An offline API testing lesson, a Spring dependency-injection variant, and Allure reports are next on the list; see the [validation report](docs/validation-report.md#future-improvements).

## Credits

Lesson 11's generic step library follows the idea of the predefined steps in the bookmarked
[selenium-cucumber](https://github.com/selenium-cucumber/selenium-cucumber-java) project (MIT licence).
The code here was written fresh, with Cucumber Expressions and `data-test` locators.

## License

[MIT](LICENSE). You may use, copy and adapt these examples, keeping the copyright notice.
