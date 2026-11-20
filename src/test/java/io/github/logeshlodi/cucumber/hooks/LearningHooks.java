package io.github.logeshlodi.cucumber.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.logeshlodi.cucumber.support.LearningWorld;

public class LearningHooks {

    private final LearningWorld world;

    public LearningHooks(LearningWorld world) {
        this.world = world;
    }

    @Before(value = "@learning", order = 1, name = "Start learning session")
    public void startLearningSession(Scenario scenario) {
        world.startSession(scenario.getName());
    }

    @After(value = "@learning", order = 1, name = "Attach learning session summary")
    public void attachLearningSummary(Scenario scenario) {
        scenario.attach(world.summary(), "text/plain", "learning-summary");
    }
}
