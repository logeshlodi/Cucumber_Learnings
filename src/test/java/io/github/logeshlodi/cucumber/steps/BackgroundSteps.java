package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.support.StudentAdmissions;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Glue for the Background lesson.
 *
 * <p>Gherkin's And, But and * keywords reuse whichever annotation the step
 * is bound with, so "And the student finished higher secondary" matches the
 * {@code @Given} below. The {@code @But} annotation exists only for
 * readability; Cucumber treats every keyword the same when matching.
 */
public class BackgroundSteps {

    private final StudentAdmissions admissions;

    public BackgroundSteps(StudentAdmissions admissions) {
        this.admissions = admissions;
    }

    @Given("the student finished high school")
    public void theStudentFinishedHighSchool() {
        admissions.finishHighSchool();
    }

    @Given("the student finished higher secondary")
    public void theStudentFinishedHigherSecondary() {
        admissions.finishHigherSecondary();
    }

    @Given("the student applied for the {string} course")
    public void theStudentAppliedForTheCourse(String course) {
        admissions.applyFor(course);
    }

    @When("the student clears the entrance exam")
    public void theStudentClearsTheEntranceExam() {
        admissions.clearEntranceExam();
    }

    @Then("the student is eligible for the {string} course")
    public void theStudentIsEligibleForTheCourse(String course) {
        assertTrue(admissions.isEligibleFor(course), () -> "Expected eligibility for " + course);
    }

    @But("the student is not eligible for the {string} course")
    public void theStudentIsNotEligibleForTheCourse(String course) {
        assertFalse(admissions.isEligibleFor(course), () -> "Did not expect eligibility for " + course);
    }
}
