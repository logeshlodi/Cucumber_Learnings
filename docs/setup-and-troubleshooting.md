# Setup, IDEs and troubleshooting

## Prerequisites

| Tool | Version | Notes |
| --- | --- | --- |
| JDK | 25 or newer | Eclipse Temurin or any OpenJDK build. The build stops with a clear message on an older JDK |
| Maven | Not needed | The Maven Wrapper downloads Maven 3.10.3 on first run |
| Git | Any recent version | |
| Chrome, Firefox or Edge | Current | Only for the `@ui` lessons |
| Docker | Current | Only for the Selenium Grid and container options |

Operating systems: Windows, macOS and Linux. CI proves Windows and Linux on every pull request.

## Step-by-step setup

```powershell
git clone https://github.com/logeshlodi/Cucumber_Learnings.git
cd Cucumber_Learnings
java -version                 # must print 25 or newer
.\mvnw.cmd verify             # macOS and Linux: ./mvnw verify
```

Open `target/cucumber-reports/cucumber.html` in a browser to see the report.

## IntelliJ IDEA

1. Open the folder; IntelliJ imports `pom.xml` as a Maven project.
2. File, Project Structure: set the SDK and language level to 25.
3. Install the bundled **Cucumber for Java** and **Gherkin** plugins if they are off.
4. Right-click a `.feature` file and choose Run. If it says no glue found, edit the run configuration and set Glue to `io.github.logeshlodi.cucumber`.
5. To run the whole suite as CI does, run `RunCucumberTest`.

## Eclipse

1. File, Import, Existing Maven Projects.
2. Install **Cucumber Eclipse Plugin** from the Eclipse Marketplace for feature-file highlighting and step navigation.
3. Window, Preferences, Java, Installed JREs: add JDK 25 and select it.
4. Run `RunCucumberTest` as a JUnit test (JUnit 5 runner).

The repository no longer commits `.project`, `.classpath` or `.settings/`; Eclipse regenerates them.

## VS Code

1. Install the extensions recommended in `.vscode/extensions.json` (VS Code offers them when you open the folder): Extension Pack for Java and Cucumber (Gherkin) Full Support.
2. Set `java.jdt.ls.java.home` to your JDK 25 if VS Code picks another JDK.
3. Run the suite from the Testing view or with `./mvnw verify` in the terminal.

## Running in CI

`.github/workflows/ci.yml` runs on every push and pull request to `main`: verify on Linux and Windows, the parallel profile, the Page Object UI lesson on its bundled mirror with Chrome (Linux and Windows) and on a Selenium Grid with Chrome and Firefox. `ui-smoke.yml` ("Live UI lessons") runs every `@ui` scenario on its live site (SauceDemo and selenium.dev) in Chrome and Firefox; start it by hand, and it also runs on pull requests that touch the UI lessons. It fails if a scenario fails or is skipped.

## Troubleshooting

| Symptom | Cause | Fix |
| --- | --- | --- |
| `This learning project needs Java 25 or newer` | An older JDK is on `PATH` or `JAVA_HOME` | Install JDK 25 and point `JAVA_HOME` at it |
| `./mvnw: Permission denied` | The executable bit was lost | `chmod +x mvnw` |
| `mvnw.cmd` shows as modified after clone | Old Git line-ending settings | `git add --renormalize .` once; `.gitattributes` keeps it fixed |
| `Cucumber needs a JSON library to write reports` | `jackson-databind` or `jackson-datatype-jdk8` was removed | Keep both Jackson dependencies in `pom.xml` |
| `The step ... is undefined` | Text in the feature does not match any expression | Copy the snippet Cucumber prints, or fix a typo; check optional text such as `device(s)` |
| `... matches more than one step definition` | Two expressions match the same text | Make one of them more specific |
| `SessionNotCreatedException` on a UI lesson | The browser is missing or Selenium Manager could not download a driver (proxy) | Install the browser, or run on the Docker Grid |
| Live UI lesson fails after sign-in on SauceDemo with a "change your password" bubble | Chrome's password-leak check (the demo password is on breach lists) | `BrowserType` turns the password manager off for Chrome and Edge; keep that option if you add a browser |
| Grid browser cannot open the bundled mirror | The container is not on the host network | Use `docker compose up -d chrome` from this repo (host networking), or turn on host networking in Docker Desktop |
| A scenario fails only in parallel | Shared or static state | Move the state into an injected class; never use static mutable fields |
| `NoTestsDiscovered` when re-running | The tag filter excluded the rerun entries | Use `scripts/rerun-failed.*`, which sets `not @wip` |
