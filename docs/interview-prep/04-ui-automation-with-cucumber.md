# Interview prep: UI automation with Cucumber and Selenium

Covers lesson 08 (Page Object UI lesson and the external sample).

## Beginner

**What is the Page Object Model?**
One class per page or component that owns its locators and offers intent-level methods (`signInAs`). Steps call those methods and never touch locators, so a markup change is fixed in one place.

**Implicit vs explicit waits?**
An implicit wait applies to every `findElement`; an explicit wait (`WebDriverWait` with `ExpectedConditions`) waits for one condition. Do not mix them: the timeouts combine unpredictably. This project sets the implicit wait to zero.

**How does Selenium 4 find the browser driver?**
Selenium Manager, built into Selenium since 4.6, detects the browser and downloads a matching driver. WebDriverManager and checked-in driver binaries are no longer needed.

## Intermediate

**How do you choose locators?**
Prefer dedicated test attributes (`data-test`), then IDs and names, then CSS. Avoid XPath tied to layout. The practice shop (SauceDemo, and the bundled mirror of it) uses `data-test` throughout; only its menu button needs an `id`.

**How do you run UI scenarios in parallel safely?**
One browser per scenario through dependency injection (`BrowserSession`), no static driver, and independent test data. Then `cucumber.execution.parallel.enabled=true` with a fixed thread count.

**How do you attach evidence on failure?**
An `@After("@ui")` hook checks `scenario.isFailed()` and calls `scenario.attach(png, "image/png", name)`. The HTML report then shows the screenshot. See `UiHooks`.

**What is a fluent Page Object API?**
Methods return a page object (the same one, or the next page), so code reads `loginPage.open(url).signInAs(user, pass).title()`.

## Advanced

**How do you support several browsers and a Grid without `if` chains?**
A Strategy (here the `BrowserType` enum) per browser, and a Factory (`DriverFactory`) that reads configuration and returns a local or `RemoteWebDriver`. The same tests then run on local Chrome, Firefox on a Grid, or a cloud provider.

**Why keep a local mirror of a public practice site?**
Public demos go down, change markup, rate-limit and add network flakiness. This project runs the Page Object lesson on the live SauceDemo shop by default, and keeps a small mirror of the same pages in the repository so blocking pull-request CI is deterministic and offline. A separate live workflow runs every UI scenario on the real sites, so drift between the mirror and the live markup shows up quickly.

**How do you make a Dockerised browser reach an app on the host?**
Host networking (`network_mode: host` on Linux), or `host.docker.internal` on Docker Desktop, or run the app in the same Docker network. This project uses host networking.

**When should UI tests not use Cucumber?**
When nobody outside the automation team reads the scenarios. Then plain JUnit or TestNG with page objects is less code. Cucumber earns its cost when the feature files are shared specifications.

## Real enterprise scenarios

- A bank runs 40 `@smoke` UI journeys on every pull request against a Selenium Grid in Kubernetes, and 1,500 regression scenarios nightly in parallel across Chrome, Firefox and Edge.
- A flaky suite is fixed by removing `Thread.sleep`, deleting the implicit wait, moving to `data-test` locators and giving each scenario its own browser.

## Generic steps or business steps (lesson 11)

- **What are generic UI steps?** A small library like "I type {string} into the {string} field" and "I click the {string} button" that drives any page by element names. Testers can write scenarios with no new Java.
- **Why do many teams move away from them?** Scenarios turn into click scripts: they say how, not what, so they do not document the rule, and a redesign breaks many feature files. Business steps ("a locked-out shopper tries to sign in") push the clicks into Page Objects, so one class changes.
- **Is there a place for generic steps?** Quick smoke checks of a page nobody has modelled yet, or exploratory automation by testers. Keep them out of the living documentation, and never mix both styles in one scenario.
- **Real-world scenario:** an inherited suite of 600 click-by-click scenarios breaks with every UI release. Group the scenarios by business goal, write one business step and Page Object per goal, migrate the most-read features first, and keep the generic library only for smoke checks.

## Common mistakes

- `Thread.sleep` instead of explicit waits.
- Assertions inside page objects, so a page cannot be used for negative checks.
- One shared browser for the whole run: fast until the first test leaves it in a bad state.
- Locators copied into step definitions.

## Performance and security considerations

- Start the browser lazily so non-UI scenarios never open one (`BrowserSession.driver()`).
- Run headless in CI; use a Grid to scale out.
- Read credentials from environment variables or a secret store; this project's demo pair is public by design.

## Official documentation

- Selenium documentation: https://www.selenium.dev/documentation/
- Waits: https://www.selenium.dev/documentation/webdriver/waits/
- Selenium Manager: https://www.selenium.dev/documentation/selenium_manager/
- Selenium Grid: https://www.selenium.dev/documentation/grid/
- Docker Selenium images: https://github.com/SeleniumHQ/docker-selenium
