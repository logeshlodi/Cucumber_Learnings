# Learning roadmap

Work through the lessons in order. Each step lists the feature file to read, the glue to read next to it, and a short exercise. Run one lesson at a time with its tag, for example:

```powershell
.\mvnw.cmd test "-Dcucumber.filter.tags=@basics"
```

Every exercise should end with `.\mvnw.cmd verify` passing. If you break a scenario on purpose, read the failure message first: learning to read Cucumber's output is half the skill.

## Stage 1: Foundations (beginner)

| Step | Lesson | Read | Exercise |
| --- | --- | --- | --- |
| 1 | Install and run | `README.md`, `pom.xml`, `runner/CucumberRunner.java`, `cucumber.properties` | Run `verify`, open `target/cucumber-reports/cucumber.html`, find the attachment from the hooks lesson |
| 2 | Gherkin basics | `01-basics/01-gherkin-basics.feature`, `steps/BasicsSteps.java` | Add a scenario that opens a second lesson; reuse the existing steps without writing new glue |
| 3 | Background and keywords | `01-basics/02-background-and-step-keywords.feature`, `steps/BackgroundSteps.java` | Add a "Commerce" course scenario that uses `But` to show one course the student is not eligible for |
| 4 | Cucumber Expressions | `02-expressions/01-cucumber-expressions.feature`, `steps/ExpressionsSteps.java` | Add a `{float}` step and an optional-text step such as `I read {int} page(s)` |
| 5 | Scenario Outlines and tables | `03-data/01-scenario-outlines-and-datatables.feature`, `steps/DataSteps.java` | Add an Examples row for 0 of 4 lessons and predict the result before running it |
| 6 | Data table shapes | `03-data/02-data-table-shapes-and-login.feature`, `steps/LoginSteps.java` | Add a third Examples block tagged `@locked` and run only it with a tag expression |

## Stage 2: Working glue (intermediate)

| Step | Lesson | Read | Exercise |
| --- | --- | --- | --- |
| 7 | Regex and custom types | `02-expressions/02-regular-expressions-and-custom-types.feature`, `steps/RegexAndTypesSteps.java`, `support/JacksonTransformers.java` | Write a `{duration}` parameter type that reads `90 minutes` into `java.time.Duration` |
| 8 | Transpose and the table API | `03-data/03-transpose-and-table-api.feature`, `steps/TableApiSteps.java` | Break a value in "the lesson titles are:" and read the `TableDiffException` output |
| 9 | Hooks and attachments | `04-hooks/01-tags-hooks-and-attachments.feature`, `hooks/LearningHooks.java` | Attach a JSON summary (`application/json`) next to the text one |
| 10 | Hook kinds and order | `04-hooks/02-hook-kinds-and-order.feature`, `hooks/OrderedHooks.java` | Add a `@Before` with `order = 5` and update the expected order table |
| 11 | Rules and Doc Strings | `05-documentation/*.feature`, `steps/DocumentationSteps.java`, `steps/DocStringSteps.java` | Add a `"""yaml` Doc String type (hint: Jackson has a YAML module; add it to `pom.xml` first) |
| 12 | Scenario state with DI | `06-state/01-dependency-injection.feature`, `support/LearningWorld.java` | Explain in a comment why `StateSteps` and `BasicsSteps` see the same `LearningWorld` in one scenario but not across scenarios |
| 13 | Gherkin in other languages | `09-i18n/01-gherkin-en-francais.feature`, `steps/FrenchSteps.java` | Translate the basics scenario to another language from the Gherkin language list |
| 14 | Tag expressions and status | `10-tags-and-status/01-tag-expressions-and-status.feature` | Add rows for `not (@a or @b)` and run the `@wip` scenario to see a pending result |

## Stage 3: Enterprise practice (advanced)

| Step | Lesson | Read | Exercise |
| --- | --- | --- | --- |
| 15 | Page Object UI lesson | `08-ui/01-page-object-login.feature`, `ui/pages/*`, `ui/BrowserSession.java` | Add a "product count" check to `DashboardPage` without changing any locator outside that class |
| 15b | Generic steps or business steps | `11-step-styles/*.feature`, `ui/GenericUiSteps.java`, `ui/ShopperSteps.java` | Rename `data-test="username"` in the bundled page and count how many feature files each style makes you change; then put it back |
| 15c | Every common control (live) | `13-ui-controls/*.feature`, `ui/ControlsSteps.java` | Add a scenario for the-internet's `/frames` page; then run only part 3 with `-Pui "-Dcucumber.features=classpath:features/13-ui-controls/03-jquery-ui-widgets.feature"` |
| 16 | Browsers and Grid | `ui/BrowserType.java`, `ui/DriverFactory.java`, `docker-compose.yml` | Run the UI lesson on Firefox on the Grid, then in parallel |
| 17 | Failure evidence | `ui/UiHooks.java` | Make a UI scenario fail and find its screenshot in the HTML report |
| 18 | Parallel runs | `pom.xml` `parallel` profile | Explain why the suite is safe in parallel (scenario-scoped objects, no static mutable state except the read-only practice site) |
| 19 | Re-running failures | `scripts/rerun-failed.*` | Fail two scenarios, then re-run only those |
| 19b | Dashboard report | `pom.xml` `reports` profile | Run `./mvnw verify -Preports`, open `target/cucumber-html-reports/overview-tags.html`, and find the slowest step; then add a `Browser` classification for UI runs |
| 20 | CI/CD | `.github/workflows/*.yml` | Add a job that runs only `@smoke` scenarios on pull requests |
| 21 | Responsible AI checks | `07-ai/01-responsible-ai.feature`, `support/SafeLearningAssistant.java` | Add a rule that the assistant never answers with an email address |

## Stage 4: Interview readiness

Read the files in [interview-prep](interview-prep/) after each stage. Answer each question out loud before reading the answer, then explain one of the exercises you did as a "real-world scenario". The [enterprise notes](enterprise-notes.md) cover the trade-off questions senior interviews ask.
