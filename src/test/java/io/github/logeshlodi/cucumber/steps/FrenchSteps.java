package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Soit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Glue for the French feature. Cucumber matches on the step text, so an
 * English annotation would also work; the French annotations only keep the
 * glue readable for a French-speaking team.
 */
public class FrenchSteps {

    private boolean sessionActive;
    private String openedLesson;
    private int completed;

    @Soit("une session d'apprentissage en français")
    public void uneSessionDApprentissage() {
        sessionActive = true;
    }

    @Quand("j'ouvre la leçon {string}")
    public void jOuvreLaLecon(String lesson) {
        assertTrue(sessionActive);
        openedLesson = lesson;
    }

    @Alors("la leçon ouverte est {string}")
    public void laLeconOuverteEst(String lesson) {
        assertEquals(lesson, openedLesson);
    }

    @Quand("je termine {int} leçons")
    public void jeTermineLecons(int count) {
        completed += count;
    }

    @Alors("j'ai terminé {int} leçons")
    public void jaiTermineLecons(int count) {
        assertEquals(count, completed);
    }
}
