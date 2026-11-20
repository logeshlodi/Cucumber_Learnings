# Cucumber Learnings

[![Verify learning scenarios](https://github.com/logeshlodi/Cucumber_Learnings/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/logeshlodi/Cucumber_Learnings/actions/workflows/ci.yml)

A modern, runnable learning lab for Behaviour-Driven Development (BDD) with Java and Cucumber-JVM. It favours small, deterministic examples so that `mvn verify` proves something useful locally and in CI.

## Stack

- Java 25
- Cucumber-JVM 8.1.0 on the JUnit Platform
- JUnit 6.1.3 and Maven Surefire
- PicoContainer for scenario-scoped state
- Jackson for typed Doc Strings
- Selenium 4.53.0 for an optional, headless UI example

## Quick start

Prerequisites: Java 25. The Maven Wrapper is included, so Maven does not need to be installed separately.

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

| Area | What to learn |
| --- | --- |
| Gherkin fundamentals | Features, scenarios, backgrounds, tags, and readable Given/When/Then language |
| Cucumber Expressions | Built-in typed expressions and a custom `@ParameterType` |
| Scenario Outlines and tables | Examples, `DataTableType`, and mapping a table to a Java record |
| Hooks and reporting | Conditional, named hooks and scenario attachments |
| Rules and Doc Strings | Business rules and typed JSON Doc Strings with `@DocStringType` |
| Scenario state | Constructor injection and scenario-scoped state with PicoContainer |
| Parallel execution | An opt-in Cucumber parallel profile that keeps scenario state isolated |
| UI automation | A tagged, headless Selenium sample that is intentionally excluded from default CI |
| AI quality | Deterministic BDD contracts for redaction and human review—no API key or live model required |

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
```

`@ui` scenarios use a public Selenium demonstration page and are excluded from regular verification to keep the normal learning path fast and reliable. Selenium Manager manages the browser driver automatically; the test process ignores stale driver binaries on `PATH` so it can resolve a browser-matched driver.

## Responsible AI lesson

The AI examples are deliberately deterministic: they teach how to express safety and quality expectations in Gherkin without putting tokens, customer data, or a live model dependency in CI. A real-model integration should be added behind a `@live-ai` tag, read credentials only from GitHub Secrets or environment variables, and run manually rather than in pull-request CI.

## Automation

- `Verify learning scenarios` runs on pushes and pull requests to `main`, caches Maven dependencies, executes `mvn verify`, and uploads test reports.
- `Optional UI smoke test` is manual-only because it uses a browser and an external page.
- Dependabot checks Maven and GitHub Actions dependencies weekly.

## Contributing a new lesson

1. Add a focused `.feature` file in the next numbered topic directory.
2. Add glue that demonstrates one concept clearly and keeps default scenarios deterministic.
3. Tag external, slow, work-in-progress, or live-AI scenarios (`@ui`, `@external`, `@wip`, `@live-ai`).
4. Run `.\mvnw.cmd verify` before committing.
