# Cucumber Learnings

[![Verify learning scenarios](https://github.com/logeshlodi/Cucumber_Learnings/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/logeshlodi/Cucumber_Learnings/actions/workflows/ci.yml)

A modern, runnable learning lab for Behaviour-Driven Development (BDD) with Java and Cucumber-JVM. It favours small, deterministic examples so that `mvn verify` proves something useful locally and in CI.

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
git clone https://github.com/logeshlodi/Cucumber_Learnings.git
cd Cucumber_Learnings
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
| 01 | Gherkin fundamentals | `01-basics/gherkin-basics.feature` | Features, scenarios, tags and readable Given/When/Then |
| 01 | Background and keywords | `01-basics/background-and-step-keywords.feature` | Shared Background steps, And, But and the `*` keyword |
| 02 | Cucumber Expressions | `02-expressions/cucumber-expressions.feature` | `{int}`, `{double}`, `{word}`, `{string}`, optional text, alternatives and a custom `@ParameterType` |
| 02 | Regex and custom types | `02-expressions/regular-expressions-and-custom-types.feature` | Anchored regex steps, a two-group `{money}` type, the anonymous `{}` parameter and `@DefaultParameterTransformer` |
| 03 | Outlines and tables | `03-data/scenario-outlines-and-datatables.feature` | Examples and `@DataTableType` mapping rows to a Java record |
| 03 | Data table shapes | `03-data/data-table-shapes-and-login.feature` | Tables as lists, lists of maps and key/value maps; tagged Examples blocks |
| 03 | Transpose and the table API | `03-data/transpose-and-table-api.feature` | `@Transpose`, default entry and cell transformers, the `DataTable` API, `DataTable.diff` and `assertAll` soft checks |
| 04 | Hooks and attachments | `04-hooks/tags-hooks-and-attachments.feature` | Named, conditional hooks and report attachments |
| 04 | Hook kinds and order | `04-hooks/hook-kinds-and-order.feature` | `@BeforeAll`, `@BeforeStep`, tag expressions on hooks, and Before/After order |
| 05 | Rules and Doc Strings | `05-documentation/rules-and-docstrings.feature` | `Rule:` blocks and typed JSON Doc Strings with `@DocStringType` |
| 05 | Doc String content types | `05-documentation/docstring-content-types.feature` | Plain-text Doc Strings, choosing a converter by content type, a Background inside a Rule, and XXE-safe XML parsing |
| 06 | Scenario state | `06-state/dependency-injection.feature` | Constructor injection and scenario-scoped state with PicoContainer |
| 07 | AI quality | `07-ai/responsible-ai.feature` | Deterministic BDD contracts for redaction and human review, no API key needed |
| 08 | UI automation | `08-ui/selenium-web-form.feature` | A tagged, headless Selenium sample, excluded from default CI |
| 09 | Gherkin in other languages | `09-i18n/gherkin-en-francais.feature` | `# language: fr`, translated keywords and `io.cucumber.java.fr` annotations |
| 10 | Tag expressions and status | `10-tags-and-status/tag-expressions-and-status.feature` | `and`, `or`, `not` and brackets checked with Cucumber's own parser, plus a `@wip` pending step |

The login lessons use an in-memory demo service with the public OrangeHRM demo pair (`Admin` / `admin123`), so they run offline. For a full Page Object UI framework, see [ui_automation_cucumber](https://github.com/logeshlodi/ui_automation_cucumber).

The feature files live under `src/test/resources/features/`, with matching Java glue under `src/test/java/io/github/logeshlodi/cucumber/`.

## Useful commands

```powershell
# Run the deterministic curriculum (default)
.\mvnw.cmd verify

# Run one topic by Cucumber tag
.\mvnw.cmd verify "-Dcucumber.filter.tags=@data"

# Run deterministic scenarios concurrently
.\mvnw.cmd verify -Pparallel

# Run the optional Selenium lesson locally or from its manual GitHub workflow
.\mvnw.cmd verify -Pui

# Run every lesson, including the optional UI scenario
.\mvnw.cmd verify -Pall

# See a pending step: the @wip scenario fails on purpose until it is automated
.\mvnw.cmd test "-Dcucumber.filter.tags=@wip"

# Check that every step has glue without running anything
.\mvnw.cmd test -Pall "-Dcucumber.execution.dry-run=true"
```

`@ui` scenarios use a public Selenium demonstration page and are excluded from regular verification to keep the normal learning path fast and reliable. Selenium Manager manages the browser driver automatically; the test process ignores stale driver binaries on `PATH` so it can resolve a browser-matched driver.

## Responsible AI lesson

The AI examples are deliberately deterministic: they teach how to express safety and quality expectations in Gherkin without putting tokens, customer data, or a live model dependency in CI. A real-model integration should be added behind a `@live-ai` tag, read credentials only from GitHub Secrets or environment variables, and run manually rather than in pull-request CI.

## Automation

- `Verify learning scenarios` runs on pushes and pull requests to `main` on Linux and Windows, caches Maven dependencies, runs `mvnw verify` (and the parallel profile on Linux), and uploads test reports.
- `Optional UI smoke test` is manual-only because it uses a browser and an external page.
- Dependabot checks Maven and GitHub Actions dependencies weekly.

## Contributing a new lesson

1. Add a focused `.feature` file in the next numbered topic directory.
2. Add glue that demonstrates one concept clearly and keeps default scenarios deterministic.
3. Tag external, slow, work-in-progress, or live-AI scenarios (`@ui`, `@external`, `@wip`, `@live-ai`).
4. Run `.\mvnw.cmd verify` before committing.
