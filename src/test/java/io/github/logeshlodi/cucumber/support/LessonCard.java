package io.github.logeshlodi.cucumber.support;

/** One row of a lesson table. Jackson fills it from the column names. */
public record LessonCard(String title, Difficulty level, int minutes) {
}
