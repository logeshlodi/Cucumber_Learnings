package io.github.logeshlodi.cucumber.support;

/** Lesson difficulty. Jackson turns "ADVANCED" in a feature file into {@code ADVANCED}. */
public enum Difficulty {
    BEGINNER(1),
    INTERMEDIATE(2),
    ADVANCED(3);

    private final int rank;

    Difficulty(int rank) {
        this.rank = rank;
    }

    public int rank() {
        return rank;
    }
}
