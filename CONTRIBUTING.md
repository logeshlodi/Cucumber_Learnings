# Contributing

This is a learning repository, so every change should make a concept easier to learn or keep the examples runnable.

## Add or change a lesson

1. Put the feature file in the numbered folder for its topic under `src/test/resources/features/`, or start the next number for a new topic. Name it `NN-topic.feature` with the next number in that folder, in learning order (for example `03-data/04-my-new-lesson.feature`).
2. Put its glue under `src/test/java/io/github/logeshlodi/cucumber/` (`steps/`, `hooks/`, `support/` or `ui/`). Keep step definitions thin and put rules in small support classes. Class names end in their role (`...Steps`, `...Hooks`, `...Page`, `...Runner`); methods and variables are camelCase and say what they hold.
3. Every `Then` step must assert something. A scenario that can never fail teaches nothing.
4. Keep the default run deterministic and offline. Tag anything else:
   - `@ui` needs a browser (and runs on its live site by default), `@local` also has a bundled offline mirror, `@external` needs the internet,
   - `@wip` is unfinished, `@live-ai` calls a real model.
5. Explain the "why" in a short Javadoc comment, and add the lesson to the table in `README.md` and to `docs/learning-roadmap.md`.
6. If the lesson introduces an interview topic, add or update a question in `docs/interview-prep/`.

## Before you open a pull request

```powershell
.\mvnw.cmd verify
.\mvnw.cmd test -Pparallel
.\mvnw.cmd test -Pall "-Dcucumber.execution.dry-run=true"
```

For UI changes, also run `.\mvnw.cmd test -Pui` (live sites) and `.\mvnw.cmd test -Pui-local` (the bundled mirror), or the Grid commands in the README.

## Style

- Java 25, records for value objects, constructor injection, no static mutable state.
- Business language in feature files: no locators, URLs or SQL.
- No secrets, personal data or real customer data anywhere in the repository. The OrangeHRM demo pair (`Admin` / `admin123`) is public and the only credential allowed.
- Commit messages say what changed and why.
