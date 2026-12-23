package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.hooks.OrderedHooks;
import io.github.logeshlodi.cucumber.support.HookJournal;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HookOrderSteps {

    private final HookJournal journal;

    public HookOrderSteps(HookJournal journal) {
        this.journal = journal;
    }

    @Given("a step that does nothing")
    public void aStepThatDoesNothing() {
        // Intentionally empty: the lesson only counts the step hooks around it.
    }

    @When("another step that does nothing")
    public void anotherStepThatDoesNothing() {
        // Intentionally empty.
    }

    @Then("the before hooks ran in this order:")
    public void theBeforeHooksRanInThisOrder(List<String> expected) {
        assertEquals(expected, journal.beforeHooks());
    }

    @Then("the BeforeAll hook ran once for the whole run")
    public void theBeforeAllHookRanOnce() {
        assertEquals(1, OrderedHooks.beforeAllRuns());
    }

    @Then("the step hooks have run {int} times before and {int} times after this step")
    public void theStepHooksHaveRun(int before, int after) {
        assertEquals(before, journal.beforeSteps());
        assertEquals(after, journal.afterSteps());
    }
}
