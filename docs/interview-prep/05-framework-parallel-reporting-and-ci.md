# Interview prep: framework, parallel runs, reporting and CI/CD

Covers the build, runner and automation files: `pom.xml`, `RunCucumberTest`, `cucumber.properties`, `.github/workflows`, `docker-compose.yml` and `scripts/`.

## Beginner

**How does Cucumber run on the JUnit Platform?**
`cucumber-junit-platform-engine` is a JUnit Platform test engine. A `@Suite` class with `@IncludeEngines("cucumber")` and `@SelectPackages("features")` tells Surefire what to run. The older `@RunWith(Cucumber.class)` runner belongs to JUnit 4 and is deprecated.

**Where is Cucumber configured?**
In `src/test/resources/cucumber.properties` (glue, plugins) and through JUnit Platform configuration parameters or system properties such as `cucumber.filter.tags`.

**Which reports does this project produce?**
HTML, JSON and JUnit XML from Cucumber, plus Surefire's XML, all under `target/`, and uploaded by CI as artifacts.

## Intermediate

**How do you run scenarios in parallel?**
`cucumber.execution.parallel.enabled=true` with `cucumber.execution.parallel.config.strategy=fixed` and a parallelism value (this project's `parallel` profile). Scenarios run on a ForkJoin pool; state must be scenario-scoped.

**How do you re-run failed scenarios?**
The `rerun` plugin writes `file.feature:line` entries. With the JUnit Platform engine, pass them comma separated in `cucumber.features` (the engine does not read `@rerun.txt` files). `scripts/rerun-failed.sh` and `.ps1` do this.

**Why use the Maven Wrapper and Maven Enforcer?**
The wrapper pins the Maven version for every developer and CI agent. Enforcer stops the build with a clear message on an old JDK or Maven and checks that dependency versions converge.

**What is a BOM and why import one?**
A Bill of Materials (`cucumber-bom`, `junit-bom`) manages compatible versions of a library family, so modules never drift apart.

## Advanced

**Retry vs rerun: which is better?**
Neither is a fix. An automatic in-process retry hides flakiness; a rerun of failures afterwards at least reports the first failure. Track flaky scenarios, quarantine them with a tag and an owner, and fix the cause. This project offers rerun only, on purpose.

**How would you scale a large suite?**
Tag-based pipelines (smoke on every PR, full regression nightly), parallel threads within a JVM, sharding across CI jobs, a Selenium Grid (or cloud grid) for browsers, test data created per scenario, and reports merged across shards.

**How do you keep secrets out of a test framework?**
Read them from environment variables or the CI secret store, never from feature files or properties in Git; give CI tokens least privilege (`permissions: contents: read`); scan commits for secrets. The responsible-AI lesson shows the same idea at the content level.

**How do you make CI reproducible across operating systems?**
A matrix (this repo runs Linux and Windows), `.gitattributes` for line endings, the Maven Wrapper, Java version from `.java-version`, and no reliance on locally installed drivers.

## Real enterprise scenarios

- Pull requests run `@smoke` in 5 minutes; merges to main run the full suite in parallel across 4 shards; a nightly job runs cross-browser on a Grid and posts the HTML report link to the team channel.
- A suite with random failures turns out to share one test account across parallel scenarios; giving each scenario its own data fixes 80% of the "flakes".

## Common mistakes

- Committing `target/` or reports to Git (this repo's history once had them).
- Hardcoding driver paths or browser versions.
- Running the whole regression suite on every pull request, so people stop waiting for it.
- Re-running failures until green and calling it stable.

## Trade-offs and performance

- More threads finish faster until the CPU, the Grid or the system under test saturates; measure, then pick the thread count.
- Docker gives identical environments but adds image pull time; cache images in CI.

## Official documentation

- JUnit Platform engine: https://github.com/cucumber/cucumber-jvm/tree/main/cucumber-junit-platform-engine
- Cucumber reporting: https://cucumber.io/docs/cucumber/reporting/
- Maven Enforcer: https://maven.apache.org/enforcer/maven-enforcer-plugin/
- Maven Wrapper: https://maven.apache.org/wrapper/
- GitHub Actions: https://docs.github.com/actions
