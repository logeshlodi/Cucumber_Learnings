package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.support.LearningWorld;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BasicsSteps {

    private final LearningWorld world;

    public BasicsSteps(LearningWorld world) {
        this.world = world;
    }

    @Given("a fresh learning session")
    public void aFreshLearningSession() {
        world.activateSession();
    }

    @When("I open the {string} lesson")
    public void iOpenTheLesson(String lesson) {
        world.openLesson(lesson);
    }

    @Then("the learning session is active")
    public void theLearningSessionIsActive() {
        assertTrue(world.isSessionActive());
    }

    @Then("the opened lesson is {string}")
    public void theOpenedLessonIs(String lesson) {
        assertEquals(lesson, world.openedLesson());
    }
}
