# Enterprise notes

Why each significant part of this repository is built the way it is, and when you would choose differently.

## Cucumber on the JUnit Platform

- **Why enterprises use it:** one test engine model shared with JUnit 5/6 tests, so IDEs, Surefire, Gradle and CI test tabs all understand the results.
- **When not to use it:** a TestNG-only organisation can use `cucumber-testng` instead; the Gherkin and glue stay the same.
- **Advantages:** parallel execution built in, standard reports, configuration parameters instead of runner annotations.
- **Disadvantages:** the JUnit 4 `@CucumberOptions` habits do not carry over; rerun files need the `cucumber.features` workaround.
- **Scalability:** scenarios run concurrently in one JVM; shard across CI jobs by feature folder or tag for more.
- **Maintainability:** configuration lives in one properties file and the POM.
- **Performance impact:** low; JVM start-up dominates for small suites.
- **Security:** none specific; keep secrets out of configuration files.

## Dependency injection with PicoContainer

- **Why:** shares objects between step classes within one scenario and discards them afterwards, the basis of safe parallel runs.
- **When not to use it:** if the system under test is a Spring Boot app, use `cucumber-spring` so steps can use real beans.
- **Advantages:** no configuration; constructor injection is plain Java.
- **Disadvantages:** no scopes beyond the scenario; complex object graphs are better served by Spring or Guice.
- **Scalability and maintainability:** small focused classes (`StudentAdmissions`, `DemoLoginService`, `BrowserSession`) keep each step class short.
- **Performance:** negligible.
- **Security:** none specific.

## Default transformers with Jackson

- **Why:** one converter for every record and enum used in steps and tables, so new lessons need no conversion code.
- **When not to use it:** for types with real parsing rules (money, dates, time zones); write explicit `@ParameterType` and `@DataTableType`s.
- **Advantages:** far less glue.
- **Disadvantages:** conversion rules are implicit; the one-column-enum gotcha shown in `TableApiSteps`.
- **Security:** Jackson only maps into the declared target type here (`convertValue` to a known class), which avoids polymorphic deserialisation risks. Never enable default typing for test input.

## A live practice site, with a local mirror for blocking CI

- **Why:** learners should see a real site (the Page Object lesson defaults to SauceDemo), while pull-request CI stays deterministic, offline and fast on a bundled mirror of the same pages.
- **When not to use it:** when the goal is to test your own product, point the same Page Objects at your test environment instead.
- **Advantages:** the mirror has no outages, redesigns or rate limits and full control of timing (its 300 ms delays teach explicit waits); the live workflow catches markup changes on the real site.
- **Disadvantages:** the mirror must be kept in step with the live site by hand; the live workflow can fail when a public site is down, so it does not block pushes to `main`.
- **Security:** the server binds to the loopback address only, and serves a read-only folder.

## Page Object Model, Strategy and Factory for browsers

- **Why:** locators change in one place, browsers are added with one enum constant, and local, Grid or cloud execution is a configuration change.
- **When not to use it:** a two-scenario smoke check does not need the layers; a very large app may want the Page Component pattern (one class per reusable widget) as well.
- **Advantages:** readable steps, easy cross-browser runs.
- **Disadvantages:** more classes; teams must agree where assertions live (here: steps, not pages).
- **Scalability:** `BrowserSession` per scenario plus a Grid scales horizontally.
- **Performance:** browsers start lazily, so non-UI scenarios never pay for one.
- **Security:** Grid URLs and cloud credentials come from properties or environment variables, never from code.

## Selenium Grid in Docker

- **Why:** identical browsers on every machine and in CI, no local browser installs, live viewing for debugging.
- **When not to use it:** for a quick local debug session a local headed browser is simpler.
- **Disadvantages:** image downloads, host networking limits on Docker Desktop.
- **Scalability:** the same tests run on a Kubernetes Grid or a cloud provider by changing `cucumber.ui.remote.url`.
- **Security:** the noVNC viewer has a well-known default password; never expose a Grid to the internet.

## Rerun instead of automatic retry

- **Why:** a rerun keeps the first failure in the report and makes flakiness visible.
- **When not to use it:** never as a way to make a pipeline green.
- **Trade-off:** automatic retries reduce noise but hide real intermittent bugs; if a team adds them, it should also report how many scenarios passed only on retry.

## CI matrix on Linux and Windows

- **Why:** most learners run Windows locally while most CI runs Linux; testing both catches line-ending and path problems (the `mvnw.cmd` line-ending fix in phase 1 came from this).
- **Cost:** roughly double CI minutes for the verify job; concurrency cancellation offsets it.
- **Security:** workflows run with `permissions: contents: read`.

## Deterministic AI checks

- **Why:** pull-request CI must not depend on a paid, variable, external model or carry secrets.
- **When not to use it:** to evaluate a real model's quality; add tagged `@live-ai` scenarios that run on a schedule with secrets from the CI store.
