package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.tagexpressions.Expression;
import io.cucumber.tagexpressions.TagExpressionException;
import io.cucumber.tagexpressions.TagExpressionParser;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class TagExpressionSteps {

    private List<String> scenarioTags = List.of();
    private Boolean matches;
    private RuntimeException parseError;

    @Given("a scenario tagged {string}")
    public void aScenarioTagged(String tags) {
        scenarioTags = Arrays.asList(tags.trim().split("\\s+"));
    }

    @When("the run is filtered with {string}")
    public void theRunIsFilteredWith(String expression) {
        try {
            Expression parsed = TagExpressionParser.parse(expression);
            matches = parsed.evaluate(scenarioTags);
        } catch (TagExpressionException exception) {
            parseError = exception;
        }
    }

    @Then("the scenario is selected")
    public void theScenarioIsSelected() {
        assertEquals(Boolean.TRUE, matches);
    }

    @Then("the scenario is skipped")
    public void theScenarioIsSkipped() {
        assertEquals(Boolean.FALSE, matches);
    }

    @Then("the tag expression is rejected")
    public void theTagExpressionIsRejected() {
        assertInstanceOf(TagExpressionException.class, parseError);
    }

    /** PendingException marks a step as "not written yet" instead of passing or failing it. */
    @Given("a step that is not automated yet")
    public void aStepThatIsNotAutomatedYet() {
        throw new PendingException("Automate this step before removing @wip");
    }
}
