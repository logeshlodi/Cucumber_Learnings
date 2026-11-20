package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.support.Learner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExpressionsSteps {

    private int practiceExercises;
    private Learner learner;
    private String currentModule;

    @ParameterType("[A-Z][a-z]+")
    public Learner learner(String name) {
        return new Learner(name);
    }

    @Given("I have {int} practice exercises")
    public void iHavePracticeExercises(int exercises) {
        practiceExercises = exercises;
    }

    @When("I complete {int} practice exercise")
    public void iCompletePracticeExercise(int completed) {
        practiceExercises -= completed;
    }

    @Then("I have {int} practice exercises left")
    public void iHavePracticeExercisesLeft(int expectedExercises) {
        assertEquals(expectedExercises, practiceExercises);
    }

    @Given("learner {learner} starts the {string} module")
    public void learnerStartsTheModule(Learner learner, String module) {
        this.learner = learner;
        this.currentModule = module;
    }

    @Then("the learner name is {string}")
    public void theLearnerNameIs(String name) {
        assertEquals(name, learner.name());
    }

    @Then("the current module is {string}")
    public void theCurrentModuleIs(String module) {
        assertEquals(module, currentModule);
    }
}
