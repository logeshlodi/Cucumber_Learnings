# Interview prep: hooks, scenario state and tags

Covers lessons 04 (hooks), 06 (dependency injection) and 10 (tag expressions and status).

## Beginner

**What hooks does Cucumber-JVM have?**
`@Before`, `@After` (around each scenario), `@BeforeStep`, `@AfterStep` (around each step), and `@BeforeAll`, `@AfterAll` (once per run, static methods).

**What is a tagged hook?**
A hook with a tag expression, such as `@Before("@ui")`, that runs only for matching scenarios.

**How do you run only some scenarios?**
`-Dcucumber.filter.tags="@smoke and not @wip"`. In this project the Maven profiles `ui`, `ui-local` and `all` set it for you.

## Intermediate

**In what order do hooks run?**
`@Before` runs lowest `order` first (default 10000); `@After` runs highest `order` first, so clean-up mirrors set-up. The lesson asserts this rather than printing it: see `OrderedHooks`.

**Why can't `@BeforeAll` take a tag expression?**
It runs once, before any scenario, so there are no tags to match.

**How do step classes share data within a scenario?**
Constructor injection. PicoContainer (or Spring, Guice) creates one instance of each class per scenario and passes the same instance to every step class that asks for it. `LearningWorld`, `HookJournal` and `BrowserSession` are shared this way.

**What is the scenario lifecycle of an injected object?**
Created when the scenario first needs it, discarded after the scenario. Nothing leaks into the next scenario, which is what makes parallel runs safe.

## Advanced

**PicoContainer vs Spring vs Guice?**
PicoContainer needs no configuration and suits test-only projects like this one. Spring fits when the system under test is a Spring app (`@CucumberContextConfiguration` with `@SpringBootTest`) and you want its beans. Guice suits Guice-based apps. Use one per project.

**Static state in step classes: why is it a problem?**
It survives between scenarios, so scenarios depend on run order, and it is shared across threads in parallel runs. The classic `static WebDriver driver` is the usual culprit. This repo has one deliberate exception: the read-only practice web server.

**What statuses can a step have?**
Passed, failed, skipped (after an earlier failure), pending (`PendingException`), undefined, ambiguous. Pending and undefined fail the run in strict mode, which is the default.

**How do you write a tag expression for "API tests that are neither slow nor in progress"?**
`@api and not (@slow or @wip)`. Operators are `and`, `or`, `not` and brackets. Lesson 10 checks expressions with Cucumber's own parser.

## Real enterprise scenarios

- A hook tagged `@db` restores a database snapshot before each data-changing scenario, and only those pay the cost.
- A team uses tags for ownership (`@team-payments`), speed (`@smoke`, `@regression`), environment (`@needs-vpn`) and state (`@wip`, `@quarantined`), and its pipelines pick sets with tag expressions.

## Common mistakes

- Putting assertions in hooks, so a failure appears in an unrelated place.
- Heavy work in `@Before` for every scenario when only a few need it.
- Using `@After` to "fix" data that a scenario should never have shared.
- Forgetting that an `@After` hook runs even when the scenario failed: check `scenario.isFailed()` when the action only makes sense on failure, as `UiHooks` does.

## Best practices

- Name hooks (`name = "Quit browser"`) so reports show what ran.
- Keep the tag vocabulary small and documented.
- Use `@wip` for unfinished scenarios and keep it excluded by default.

## Official documentation

- Hooks: https://cucumber.io/docs/cucumber/api/#hooks
- Tags and tag expressions: https://cucumber.io/docs/cucumber/api/#tags
- State and dependency injection: https://cucumber.io/docs/cucumber/state/
