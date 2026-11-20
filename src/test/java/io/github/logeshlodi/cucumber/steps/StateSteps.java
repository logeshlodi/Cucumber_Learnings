package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.support.LearningWorld;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StateSteps {

    private final LearningWorld world;

    public StateSteps(LearningWorld world) {
        this.world = world;
    }

    @Given("{string} starts a learning plan")
    public void startsALearningPlan(String learnerName) {
        world.startLearningPlan(learnerName);
    }

    @When("the learner completes {string}")
    public void theLearnerCompletes(String lesson) {
        world.completeLesson(lesson);
    }

    @Then("{string} has completed {int} lesson")
    public void hasCompletedLessons(String learnerName, int lessonCount) {
        assertEquals(learnerName, world.learnerName());
        assertEquals(lessonCount, world.completedLessonCount());
    }
}
