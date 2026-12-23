package io.github.logeshlodi.cucumber.support;

import java.util.HashSet;
import java.util.Set;

/**
 * Tiny domain model for the Background lesson.
 *
 * <p>A student is eligible for a course only when both school stages are
 * finished, they applied for that course, and they cleared the entrance exam.
 * Keeping the rule in plain Java (not in the step definitions) is the habit
 * that lets the same rule be tested from Cucumber, JUnit or an API later.
 */
public final class StudentAdmissions {

    private boolean highSchool;
    private boolean higherSecondary;
    private boolean entranceCleared;
    private final Set<String> applications = new HashSet<>();

    public void finishHighSchool() {
        highSchool = true;
    }

    public void finishHigherSecondary() {
        higherSecondary = true;
    }

    public void applyFor(String course) {
        applications.add(course);
    }

    public void clearEntranceExam() {
        entranceCleared = true;
    }

    public boolean isEligibleFor(String course) {
        return highSchool && higherSecondary && entranceCleared && applications.contains(course);
    }
}
