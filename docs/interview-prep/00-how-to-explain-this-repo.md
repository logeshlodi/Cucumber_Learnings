# Interview prep: how to explain this repo

Practise the two-minute answer out loud, then open the files it names.

## Two-minute answer

"This is my Cucumber learning lab. It started in 2019 as Cucumber 4 examples on JUnit 4; I rewrote it in November 2026 and modernized it in December 2026 in four phases. It now runs on Java 25, Cucumber-JVM 8.1.0 on the JUnit Platform, JUnit 6.1.3, PicoContainer for scenario state, Jackson 2.23.1 for typed Doc Strings and Selenium 4.55.0 for the UI lessons, built with the Maven Wrapper. The feature files sit in numbered lesson folders under `src/test/resources/features`, and the Java glue is split by role: `steps`, `hooks`, `support` and `ui`. The default `./mvnw verify` runs only deterministic scenarios, so it is fast on any machine. GitHub Actions runs it on Linux and Windows, runs the same lessons in parallel, runs the UI lesson on a bundled SauceDemo mirror and on a Selenium Grid in Docker, and a separate workflow runs every `@ui` scenario on its live site. It shows that I treat BDD as readable examples with real assertions, not as Gherkin on top of print statements."

## Design choices and why

- **`BrowserSession` injected by PicoContainer**, one browser per scenario, instead of a `static` or `ThreadLocal` driver. Parallel scenarios cannot share a browser. The cost is a new browser per UI scenario.
- **`BrowserType` (Strategy) and `DriverFactory` (Factory)** in `ui/`. One place decides local or remote and which browser, with no implicit wait.
- **Tags decide what runs.** `@ui`, `@local`, `@external` and `@wip` keep the default build offline and green. The trade-off is that the live lessons only run in the "Live UI lessons" workflow, not on every push.
- **A bundled mirror of SauceDemo** in `src/test/resources/practice-site/`, served by the JDK's file server. It keeps the live site's `data-test` attributes, so the same Page Objects drive both. The mirror must be kept in step with the real site.
- **The `parallel` profile** in `pom.xml` runs scenarios with a fixed parallelism of 4. It only works because state lives in injected objects, not static fields.

## One problem I solved

- **Situation:** the 2019 lessons only printed hook order and table contents, so a broken hook order could never fail a test.
- **Task:** make every `Then` assert something real, starting with the hook lessons.
- **Action:** I added `hooks/OrderedHooks`, which records each hook in a scenario-scoped `HookJournal`, and `steps/HookOrderSteps`, which compares the recorded order with the expected list using `assertEquals`.
- **Result:** the validation report records a mutation check: swapping two `order` values failed 3 scenarios with expected and actual lists.

## Follow-up questions to expect

**How does Cucumber run on the JUnit Platform here?**
`runner/CucumberRunner` is a `@Suite` with `@IncludeEngines("cucumber")`; Surefire runs it by name. Glue and plugins are in `cucumber.properties`.

**How do you run one topic?**
By tag: `./mvnw verify "-Dcucumber.filter.tags=@data"`. The UI profiles also filter with Surefire `groups`, so a UI run does not report the other scenarios as skipped. [`pom.xml`]

**How do you prove every step has glue without running anything?**
`./mvnw test -Pall "-Dcucumber.execution.dry-run=true"`. The validation report lists it as passing.

**What happens when a UI scenario fails?**
`ui/UiHooks` attaches a screenshot and the page URL to the Cucumber report, then quits the browser.

**Generic steps or business-language steps?**
Lesson 11 shows both. `GenericUiSteps` is reusable but reads like a click script; `ShopperSteps` reads as goals over the Page Objects. Do not mix them in one suite.

## If they ask what you would improve

- An offline API testing lesson, with REST Assured against a local WireMock or JDK HTTP server.
- A Spring dependency-injection variant next to PicoContainer.
- Allure reports once an Allure adapter for Cucumber 8 is confirmed, and an Edge Grid job.
