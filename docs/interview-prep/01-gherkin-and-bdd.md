# Interview prep: Gherkin and BDD

Covers lessons 01 (basics, Background), 05 (Rules, Doc Strings) and 09 (other languages).

## Beginner

**What is BDD, and how is it different from "writing tests in Gherkin"?**
BDD is a collaboration practice: business, developers and testers agree on examples of behaviour before building it (often in a "Three Amigos" session), then automate those examples. Gherkin is only the format. A team that writes Gherkin after the code, alone, gets the cost of Cucumber without the benefit.

**Name the main Gherkin keywords.**
`Feature`, `Rule`, `Background`, `Scenario` (or `Example`), `Scenario Outline` (or `Scenario Template`) with `Examples`, the steps `Given`, `When`, `Then`, `And`, `But` and `*`, plus Doc Strings (`"""`), data tables (`|`), tags (`@`) and comments (`#`).

**What do Given, When and Then each mean?**
Given sets up context, When performs the one action under test, Then checks the outcome. Cucumber does not enforce this; it matches on step text only. The order is for the reader.

**What is a Background?**
Steps that run before every scenario in the feature (or in the Rule, if placed inside one). Lesson `01-basics/02-background-and-step-keywords.feature`.

## Intermediate

**When should you not use a Background?**
When it hides context a reader needs to understand the scenario, when it grows past a few lines, or when only some scenarios need it. Move it into the scenarios or split the feature.

**What is a Rule, and why was it added in Gherkin 6?**
A `Rule` groups scenarios that illustrate one business rule, and can have its own Background. It makes a feature file read as "rule, then examples of the rule". See `05-documentation/*.feature`.

**Doc String vs data table?**
A data table is for structured rows and columns. A Doc String is for a block of text such as JSON, XML or an email body. A Doc String can carry a content type (`"""json`) that picks a converter.

**How do you write Gherkin in another language?**
Put `# language: xx` on the first line. Keywords change (`Fonctionnalité`, `Scénario`, `Soit`), step text is matched as usual. Lesson 09.

## Advanced

**What makes a scenario good?**
One behaviour, written in business language, declarative not imperative ("When I sign in as Admin", not "When I type Admin into the username field and click the button"), independent of other scenarios, and short (roughly 3 to 7 steps).

**How do you keep thousands of scenarios maintainable?**
A shared domain vocabulary, reusable parameterised steps, features organised by business capability (not by screen or sprint), tags for ownership and speed, regular removal of duplicate or dead scenarios, and Gherkin reviews in pull requests.

**Imperative vs declarative steps: when is imperative acceptable?**
For a test of the UI itself (for example form validation), a few concrete UI steps can be the clearest way. Everywhere else, push detail down into the glue and page objects.

## Real enterprise scenarios

- A payments team writes scenarios with product owners for card authorisation rules (approve, decline by limit, decline by risk score) and keeps them as a living specification tied to each release.
- A team inherits 2,000 imperative UI scenarios. They tag the 200 that cover critical journeys `@smoke`, rewrite those declaratively first, and delete scenarios that only re-test the same screen.

## Common mistakes

- Writing scenarios after the code, so nobody outside QA reads them.
- Several When steps in one scenario: it tests more than one behaviour.
- Scenario names like "Test 1" or "Login test".
- Using a Background for data only some scenarios need.
- Relying on scenario order: each scenario must run alone and in parallel.

## Best practices and trade-offs

- Prefer business terms the product owner would use; avoid locators, URLs and SQL in feature files.
- Gherkin costs maintenance. Use it where the readable specification has an audience; plain JUnit tests are cheaper for developer-only checks.

## Official documentation

- Gherkin reference: https://cucumber.io/docs/gherkin/reference/
- Gherkin languages: https://cucumber.io/docs/gherkin/languages/
- BDD overview: https://cucumber.io/docs/bdd/
