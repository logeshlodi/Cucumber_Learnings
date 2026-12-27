# Validation report

Modernization of Cucumber_Learnings, December 23, 2026. Phases 1 to 4 (pull requests 12, 13, 14 and the documentation pull request).

## Executive summary

| Measure | Before (main at 398fad8) | After phase 4 | Notes |
| --- | --- | --- | --- |
| Overall score | 58 / 100 | 90 / 100 | Weighted average of the rows below |
| Learning quality | 55 | 92 | 8 lessons with 12 scenarios became 18 lessons with 57 scenarios, in a numbered path |
| Enterprise readiness | 50 | 85 | Page Objects, browser strategy and factory, Grid, Docker, parallel, rerun, failure evidence; no Allure or cloud grid |
| Interview readiness | 20 | 90 | Six interview files with three levels of questions, scenarios, mistakes and official links |
| Code quality | 75 | 92 | Every Then asserts; no static mutable state except the read-only practice server |
| Maintainability | 70 | 90 | Enforcer, Dependabot groups, templates, contributing guide, MIT licence |
| Documentation quality | 55 | 92 | README, roadmap, enterprise notes, setup and troubleshooting, this report |

The scores are a reviewer's judgement against the goals in the modernization brief, not a tool's output.

## How it was validated

All commands ran on OpenJDK 25.0.x on Linux unless noted.

| Check | Result |
| --- | --- |
| `./mvnw verify` | 57 scenarios: 51 passed, 6 skipped by tag (5 `@ui`, 1 `@wip`) |
| `./mvnw test -Pparallel` | Same result |
| `./mvnw test -Pall -Dcucumber.execution.dry-run=true` | Every step in every feature has glue |
| `./mvnw test "-Dcucumber.filter.tags=@wip"` | Fails with `PendingException`, as intended |
| UI lesson on Selenium Grid (Docker), Chrome and Firefox, in parallel | 4 of 4 passed on each browser |
| UI failure on purpose | Table diff shown; screenshot attached to `cucumber.json` |
| `scripts/rerun-failed.sh` | Empty file: clear message, exit 0; with entries: runs exactly those scenarios |
| Full suite inside `eclipse-temurin:25-jdk` | Same 57 / 51 / 6 |
| JDK 21 | Build stops at Enforcer with the Java 25 message |
| GitHub Actions, Linux and Windows | Verify, parallel, rerun scripts (bash and PowerShell), local Chrome UI lesson, Grid with Chrome and Firefox: all green on PR 14 |
| Mutation check on hook order | Swapping two `order` values failed 3 scenarios with expected/actual lists |

Not validated, and why:

- **Edge:** wired into `BrowserType` but not run; neither this sandbox nor the CI Grid job has Edge.
- **The live UI lessons (SauceDemo, selenium.dev):** this sandbox cannot reach public sites; the "Live UI lessons" workflow runs them in GitHub Actions (Dec 26, 2026: all 7 scenarios passed on Chrome and Firefox, none skipped).
- **macOS:** not in the CI matrix; nothing in the code is OS-specific beyond the scripts, which have bash and PowerShell versions.
- **Docker Desktop host networking:** verified on Linux only.

## External sites

| Site | Used by | Status Dec 23, 2026 | Action |
| --- | --- | --- | --- |
| opensource-demo.orangehrmlive.com | Old login lessons (history only) | Up (checked by the parallel ui_automation_cucumber review) | Replaced by an in-memory demo service, so the offline login lessons never depend on it |
| www.saucedemo.com | `08-ui/01-page-object-login.feature` (default, Dec 26, 2026) | Up from GitHub Actions | The Page Object lesson's live site; `src/test/resources/practice-site/` mirrors it for offline CI |
| www.google.co.in | Old search lesson (history only) | Not a test site | Not brought back; search pages block automation and change often |
| www.selenium.dev/selenium/web/web-form.html | `08-ui/02-selenium-web-form.feature` | Maintained by the Selenium project | Kept as the `@external` lesson; the live UI workflow runs it |

## File-by-file review

| File | Purpose | Problems found | Change and reason | Impact | Breaking |
| --- | --- | --- | --- | --- | --- |
| `pom.xml` | Build | No Java/Maven check; Jackson module looked unused | Enforcer, lint warnings, comment that both Jackson modules are needed for reports, `tag-expressions`, UI properties, `ui-local` profile | Clear errors on old JDKs | Builds on JDK below 25 now stop at once (they failed before too, less clearly) |
| `README.md` | Entry point | Selenium 4.53.0 (stale), no lesson map, no enterprise section | Lesson table, commands, enterprise practice, docs links | Easier navigation | No |
| `.github/workflows/ci.yml` | CI | Linux only, no UI in CI | Linux + Windows, parallel, rerun scripts, local Chrome and Grid UI jobs, concurrency | UI lessons tested on every PR | No |
| `.github/workflows/ui-smoke.yml` | Manual external UI run | None | Unchanged | | No |
| `.github/dependabot.yml` | Updates | One PR per dependency | Grouped minor and patch updates | Fewer PRs | No |
| `.gitattributes` | Line endings | `mvnw.cmd` stored with wrong endings; no rules for html, sh, ps1 | Normalised `mvnw.cmd`, rules added | Clean `git status` after clone | No |
| `src/test/resources/cucumber.properties` | Cucumber config | No rerun output | `rerun` plugin | Enables `scripts/rerun-failed` | No |
| `ui/BrowserSteps.java` | External UI lesson | Started its own ChromeDriver | Uses `BrowserSession` | One way to start browsers | No |
| `steps/ExpressionsSteps.java` | Expressions lesson | Only `{int}` and one custom type | Added `{double}`, `{word}`, several strings, optional and alternative text | | No |
| New feature files (8) and glue | Lessons | Concepts missing or deleted in Nov 2026 | See README lesson table | | No |
| `docs/*`, community files | Documentation | Missing | Added | | No |

Files reviewed and unchanged: `.java-version`, `.gitignore`, `.mvn/wrapper/maven-wrapper.properties`, `mvnw`, `runner/CucumberRunner.java`, `LearningHooks.java`, `BasicsSteps.java`, `DataSteps.java`, `DocumentationSteps.java`, `ResponsibleAiSteps.java`, `StateSteps.java`, the support records, `LearningWorld.java`, `SafeLearningAssistant.java`, and the feature files for lessons 01 basics, 03 outlines, 04 attachments, 05 rules, 06 state and 07 AI.

## Dependency report

| Dependency | Version | Latest stable (Maven Central, Dec 23) | Action |
| --- | --- | --- | --- |
| Java | 25 | 25 (LTS) | None |
| Maven (wrapper) | 3.10.3 | 3.10.3 | None (4.0 is still a release candidate) |
| Maven Wrapper | 3.3.4 | 3.3.4 | None |
| Cucumber BOM | 8.1.0 | 8.1.0 | None |
| JUnit BOM | 6.1.3 | 6.1.3 (6.2.0-M1 is a milestone) | None |
| Selenium | 4.55.0 | 4.55.0 | None |
| Jackson | 2.23.1 | 2.23.1 (Jackson 3.3.1 also exists) | None; see future improvements |
| maven-compiler-plugin | 3.16.0 | 3.16.0 (4.0.0-beta-5 is a beta) | None |
| maven-surefire-plugin | 3.7.0 | 3.7.0 | None |
| maven-enforcer-plugin | none | 3.7.0 | Added |
| io.cucumber:tag-expressions | transitive | from BOM | Declared, because a lesson imports it |
| actions/checkout, setup-java, upload-artifact | v7, v6, v7 | current majors | None |

Removed: nothing. Deprecated libraries in use: none. Not added on purpose: WebDriverManager (Selenium Manager replaces it), AssertJ (JUnit's `assertAll` covers soft checks here), Allure (see future improvements).

## Code quality report

- **Duplicate code:** browser start-up existed in one class; now one `DriverFactory`. Step definitions are not duplicated across lessons.
- **Complexity:** every method is short; the largest class is a page object of about 70 lines.
- **Naming:** packages by role (`steps`, `hooks`, `support`, `ui`, `ui.pages`), lessons numbered by topic.
- **Test quality:** every `Then` asserts; hook order, step hook counts and table contents are asserted instead of printed (the 2019 lessons only printed).
- **Coverage observations:** the suite is the product here; every lesson's glue runs in CI, including the UI lesson. The offline PR jobs leave out `@external` and `@wip`; the live UI workflow runs `@external` and the Page Object lesson on their live sites.

## Compatibility report

| Area | Supported | Verified |
| --- | --- | --- |
| Java | 25 or newer | 25 locally and in CI |
| Maven | 3.9 or newer (wrapper ships 3.10.3) | 3.10.3 |
| Gradle | Not used | |
| Node | Not used | |
| Browsers | Chrome, Firefox, Edge | Chrome (local and Grid), Firefox (Grid) |
| Operating systems | Windows, Linux, macOS | Windows and Linux in CI |
| CI servers | GitHub Actions; any server that runs `./mvnw verify` (Jenkins, Azure DevOps) | GitHub Actions |

## Risk report

| Level | Item | Mitigation |
| --- | --- | --- |
| Medium | Grid images use `:latest`, so a new Selenium image could change behaviour without a commit | Pin image tags when stability matters more than freshness |
| Medium | The live UI lessons depend on SauceDemo and selenium.dev | Blocking CI uses the bundled mirror; the live workflow runs by hand and on UI pull requests, not on pushes to `main` |
| Low | Edge path untested | Add an Edge Grid job if Edge becomes important |
| Low | Git history holds the 2019 code from another account and the public OrangeHRM demo login | Nothing secret; none of the 2019 code is in the current files, which the MIT licence (added in phase 4) covers |

## Future improvements

- **High priority:** none open.
- **Medium priority:** an API testing lesson (REST Assured with a local WireMock or JDK HTTP server, so it stays offline); a Spring dependency-injection variant; Allure reports once an Allure adapter for Cucumber 8 is confirmed.
- **Nice to have:** a Jackson 3 migration lesson; an Edge Grid job; macOS in the CI matrix; accessibility checks on the practice site.
