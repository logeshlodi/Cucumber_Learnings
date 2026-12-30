# Changelog

Notable changes to this learning repository. Dates are when the change reached `main`.

## Unreleased

### Interview notes (December 29, 2026)
- `docs/interview-prep/00-how-to-explain-this-repo.md`: a two-minute answer, design choices, one problem solved, follow-up questions and what I would improve, linked first from the interview-prep README and from the README's Documentation table.

### Lesson 13: every common control, live
- `13-ui-controls/`: four feature files with `ui/ControlsSteps`, one scenario per common control on live practice sites: every field of Selenium's web form (text, password, text area, disabled, read-only, select, datalist, checkbox, radio, colour, date, range), the classic the-internet pages (checkboxes, drop-down, dialogs, context menu, keys, hover, nested frames, windows, shadow DOM, slider, waits, add and remove, broken images, status codes, sortable table, endless scroll, modal, Basic auth, login, upload, location), the jQuery UI widgets (date picker, autocomplete, select menu, submenu, tooltip, modal dialog, drag and drop), and cookies, local storage and screenshots.
- Tagged `@ui @external`: the default build leaves it out, and the "Live UI lessons" workflow (`-Pui`, Chrome and Firefox) runs it, now also on pull requests that change `13-ui-controls`.

### Lesson 12: dashboard report
- Profile `reports`: maven-cucumber-reporting 5.11.0 (masterthought, LGPL-2.1, a build tool only) reads the Cucumber JSON and writes `target/cucumber-html-reports/`, with pass rates by feature, tag and step, durations, failures and run details (platform, Java, tags, build number).
- CI builds the dashboard on Linux and uploads it with the other reports. Roadmap step 19b added. Idea from the bookmarked CucumberReportsDemo and multiple-cucumber-html-reporter, written fresh.

### Lesson 11: step styles
- `11-step-styles/01-generic-ui-steps.feature` with `ui/GenericUiSteps`: a reusable UI step library (type, click, check, count by `data-test` name).
- `11-step-styles/02-business-language.feature` with `ui/ShopperSteps`: the same checks in business language over the Page Objects, with when to use each style.
- Both run in the `@ui @local` CI job on the bundled mirror and in the live UI workflow. Roadmap step 15b and interview questions added. Idea from the bookmarked selenium-cucumber project (MIT), credited in the README.

### Naming convention
- Names follow the convention shared by every learning repository: the lesson feature files are numbered in learning order inside their folders (`01-basics/01-gherkin-basics.feature`, `03-data/03-transpose-and-table-api.feature`, ...), `RunCucumberTest` is now `runner/CucumberRunner` (Surefire includes it by name), caught exceptions are named `exception`, and the Maven artifact is `io.github.logeshlodi:learn-cucumber-bdd`. Step text, tags and the scenarios CI runs are unchanged.

### UI lessons on live sites
- The Page Object lesson now runs on the live SauceDemo practice shop by default (`cucumber.ui.site=live`); the bundled practice page became a mirror of SauceDemo for offline CI (`-Pui-local`).
- "Live UI lessons" workflow (`ui-smoke.yml`): every `@ui` scenario on its live site in Chrome and Firefox, by hand or on pull requests that touch UI files; fails on any skipped scenario.
- The UI profiles also filter with Surefire `groups`, so a UI run no longer reports the 52 non-UI scenarios as skipped.
- Chrome and Edge start with the password manager off, so the leak-check bubble cannot cover the live page.

## 3.0.0 (December 2026): modernization in four phases

### Phase 4: documentation and repository hygiene
- `docs/`: learning roadmap, interview preparation for every topic, enterprise notes, setup and troubleshooting guide, validation report.
- MIT licence (`LICENSE`, and `<licenses>` in `pom.xml`).
- `CONTRIBUTING.md`, `SECURITY.md`, issue and pull request templates, `CODEOWNERS`, grouped Dependabot updates, VS Code extension recommendations.

### Phase 3: enterprise practice
- Offline Page Object UI lesson on a practice site served by the JDK.
- `BrowserType` strategy, `DriverFactory` (local or Selenium Grid; Chrome, Firefox, Edge), browser per scenario, screenshots on failure.
- Selenium Grid in Docker, CI jobs for local Chrome (Linux, Windows) and the Grid (Chrome, Firefox).
- Rerun plugin and `scripts/rerun-failed.sh` / `.ps1`.

### Phase 2: the remaining core Cucumber concepts
- Regular expression steps, multi-group parameter types, the anonymous `{}` parameter, default transformers.
- `@Transpose`, the `DataTable` API, `DataTable.diff`, cell types.
- Doc String content types, Backgrounds inside Rules, XXE-safe XML parsing.
- Gherkin in French, tag expressions, a pending `@wip` step.

### Phase 1: foundation
- Maven Enforcer for Java 25+ and Maven 3.9+, compiler lint warnings.
- CI on Linux and Windows plus the parallel profile.
- Restored the Background, data table, login and hook lessons with real assertions.

## 2.0.0 (November 2026)
- Rewritten as a modern Cucumber-JVM 8 learning lab on Java 25, JUnit 6 and the JUnit Platform, with PicoContainer, typed Doc Strings, a responsible-AI lesson and GitHub Actions.

## 1.x (2019 to 2024)
- Original Cucumber 4 and 6 examples with JUnit 4, OrangeHRM and Google UI steps, and committed reports.
