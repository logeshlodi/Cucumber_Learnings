package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.DataTableType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.github.logeshlodi.cucumber.support.Course;
import io.github.logeshlodi.cucumber.support.LearningWorld;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DataSteps {

    private final LearningWorld world;

    public DataSteps(LearningWorld world) {
        this.world = world;
    }

    @DataTableType
    public Course course(Map<String, String> entry) {
        return new Course(
                entry.get("title"),
                entry.get("level"),
                Integer.parseInt(entry.get("hours")));
    }

    @Given("the learning catalogue contains:")
    public void theLearningCatalogueContains(List<Course> courses) {
        world.replaceCatalogue(courses);
    }

    @Then("the catalogue has {int} courses")
    public void theCatalogueHasCourses(int expectedCourseCount) {
        assertEquals(expectedCourseCount, world.catalogue().size());
    }

    @Then("the catalogue includes {string} at {string} level")
    public void theCatalogueIncludesAtLevel(String title, String level) {
        assertTrue(world.catalogue().stream()
                .anyMatch(course -> course.title().equals(title) && course.level().equals(level)));
    }

    @Given("a learner has completed {int} of {int} lessons")
    public void aLearnerHasCompletedLessons(int completed, int total) {
        world.recordProgress(completed, total);
    }

    @Then("the learning progress is {int}%")
    public void theLearningProgressIs(int percentage) {
        assertEquals(percentage, world.progressPercentage());
    }
}
