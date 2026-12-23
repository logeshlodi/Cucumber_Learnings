# Interview prep: step definitions, expressions and data

Covers lessons 02 (Cucumber Expressions, regex, parameter types) and 03 (outlines, data tables, transformers).

## Beginner

**What is a step definition?**
A Java method annotated with `@Given`, `@When` or `@Then` (or `@And`, `@But`) whose expression matches step text. The annotation keyword does not affect matching.

**Name the built-in Cucumber Expression parameter types.**
`{int}`, `{float}`, `{double}`, `{long}`, `{byte}`, `{short}`, `{biginteger}`, `{bigdecimal}`, `{word}`, `{string}` and the anonymous `{}`.

**Scenario vs Scenario Outline?**
An Outline runs once per Examples row, substituting `<placeholders>`. Use it for the same behaviour with different data; use separate scenarios when the behaviour differs.

**What happens to an undefined step?**
The scenario fails as undefined, and Cucumber prints a snippet to paste. Cucumber 7 and later are strict by default, so undefined and pending steps fail the run.

## Intermediate

**Cucumber Expressions vs regular expressions?**
Expressions are easier to read and typed (`{int}` becomes an `int`). Regex gives full control for unusual formats and is common in older suites. A string starting with `^` or ending with `$` is treated as regex. See `RegexAndTypesSteps`.

**What are optional text and alternative text?**
`laptop(s)` matches "laptop" and "laptops"; `has/have` matches either word. Both avoid duplicate steps for grammar.

**How do you create a custom parameter type?**
A method annotated `@ParameterType("regex")`; its name becomes `{name}`. Several capture groups become several method arguments, as `{money}` does with amount and currency.

**List the ways a data table can reach Java.**
`DataTable`, `List<String>`, `List<List<String>>`, `Map<String, String>`, `List<Map<String, String>>`, `Map<String, List<String>>`, or a list of your own type through `@DataTableType` or a default entry transformer. `@Transpose` flips a vertical table first.

## Advanced

**What are default transformers, and what is the risk?**
`@DefaultParameterTransformer`, `@DefaultDataTableEntryTransformer` and `@DefaultDataTableCellTransformer` let a library such as Jackson convert any type with no specific converter. They save code but hide conversion rules. A gotcha shown in `TableApiSteps`: with a default entry transformer, a one-column `List<Enum>` is read as header plus objects until you add an explicit cell `@DataTableType`.

**How do you compare an expected table with actual data?**
`DataTable.diff(actual)` throws `TableDiffException` with both tables marked up, which is far easier to read than a failed `assertEquals` on two lists.

**Ambiguous steps: what are they and how do you avoid them?**
Two definitions matching the same text fail the run. Avoid them with specific wording, anchored regex, and one step library per domain concept instead of copy-pasted glue.

**How do you design reusable steps without making them vague?**
Parameterise the data, not the behaviour. "I sign in as {string}" is reusable; "I do {string} on {string}" is a scripting language in disguise.

## Real enterprise scenarios

- An ISO 8583 test suite uses a parameter type that reads `MTI 0100 with DE4 = 1000` into a message builder, so business-readable steps produce byte-exact messages.
- A team maps customer tables to records with a default entry transformer, then adds explicit `@DataTableType`s for dates and money after a timezone bug.

## Common mistakes

- Using `{string}` for numbers, then parsing by hand.
- Huge tables that are really test data files; load those from `src/test/resources` instead.
- Logic in step definitions. Keep steps thin and put rules in support classes.
- Static fields in step classes to pass data between steps; use dependency injection.

## Performance considerations

Matching is fast, but very large Examples tables multiply runtime. Group rows that test the same rule, and tag slow outlines so they can be excluded.

## Official documentation

- Cucumber Expressions: https://github.com/cucumber/cucumber-expressions#readme
- Data tables (Java): https://cucumber.io/docs/cucumber/api/#data-tables
- Step definitions: https://cucumber.io/docs/cucumber/step-definitions/
