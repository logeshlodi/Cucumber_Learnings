package io.github.logeshlodi.cucumber.support;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class LearningWorld {

    private boolean sessionActive;
    private String scenarioName;
    private String openedLesson;
    private String learnerName;
    private int completedLessons;
    private int totalLessons;
    private List<Course> catalogue = List.of();
    private final Set<String> completedLessonTitles = new LinkedHashSet<>();

    public void startSession(String scenarioName) {
        this.sessionActive = true;
        this.scenarioName = scenarioName;
        this.openedLesson = null;
    }

    public void activateSession() {
        this.sessionActive = true;
    }

    public boolean isSessionActive() {
        return sessionActive;
    }

    public void openLesson(String lesson) {
        this.openedLesson = lesson;
    }

    public String openedLesson() {
        return openedLesson;
    }

    public void replaceCatalogue(List<Course> courses) {
        this.catalogue = List.copyOf(courses);
    }

    public List<Course> catalogue() {
        return new ArrayList<>(catalogue);
    }

    public void recordProgress(int completed, int total) {
        this.completedLessons = completed;
        this.totalLessons = total;
    }

    public int progressPercentage() {
        if (totalLessons == 0) {
            return 0;
        }
        return (int) Math.round(completedLessons * 100.0 / totalLessons);
    }

    public void startLearningPlan(String learnerName) {
        this.learnerName = learnerName;
        this.completedLessonTitles.clear();
    }

    public void completeLesson(String lesson) {
        completedLessonTitles.add(lesson);
    }

    public String learnerName() {
        return learnerName;
    }

    public int completedLessonCount() {
        return completedLessonTitles.size();
    }

    public String summary() {
        return "scenario=%s, active=%s, openedLesson=%s, completedLessons=%d"
                .formatted(scenarioName, sessionActive, openedLesson, completedLessonTitles.size());
    }
}
