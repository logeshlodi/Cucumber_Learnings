package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;


@RunWith(Cucumber.class)

@CucumberOptions(
		features="featureFiles" , 
		glue={"stepDefinitions","hooks"},
		dryRun=false,
		snippets = SnippetType.CAMELCASE,
		monochrome=true,
		plugin={"pretty","html:CucumberReports", "html:report/WebReport", "json:report/jsonreport.json","junit:report/xmlreport.xml"},
		publish=true
		//tags={"@BackgroundExample"}
		)
public class RunnerClass {
	// it should combine the feature file and the step definition
	// Runnner define
}
