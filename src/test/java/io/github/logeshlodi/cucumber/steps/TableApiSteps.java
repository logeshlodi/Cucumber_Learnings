package io.github.logeshlodi.cucumber.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.Transpose;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.github.logeshlodi.cucumber.support.Difficulty;
import io.github.logeshlodi.cucumber.support.LessonCard;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TableApiSteps {

    private LessonCard card;
    private List<LessonCard> cards = List.of();
    private List<Difficulty> levels = List.of();
    private DataTable timetable;

    /**
     * A cell-level {@code @DataTableType}: one cell in, one value out.
     *
     * <p>Without it, a one-column {@code List<Difficulty>} hits a gotcha: with
     * a default entry transformer registered, Cucumber reads the first cell
     * as a header and tries to map the rest as objects. An explicit converter
     * always wins over a default one.
     */
    @DataTableType
    public Difficulty difficulty(String cell) {
        return Difficulty.valueOf(cell.trim());
    }

    /** The table is written vertically; {@code @Transpose} turns it into header + one row. */
    @Given("this lesson card:")
    public void thisLessonCard(@Transpose LessonCard lessonCard) {
        card = lessonCard;
    }

    @Then("the lesson card is {string} at {} level for {int} minutes")
    public void theLessonCardIs(String title, Difficulty level, int minutes) {
        assertEquals(new LessonCard(title, level, minutes), card);
    }

    @Given("these lesson cards:")
    public void theseLessonCards(List<LessonCard> lessonCards) {
        cards = List.copyOf(lessonCards);
    }

    @Then("the total study time is {int} minutes")
    public void theTotalStudyTimeIs(int minutes) {
        assertEquals(minutes, cards.stream().mapToInt(LessonCard::minutes).sum());
    }

    /**
     * {@code diff} compares two tables and, on a mismatch, throws an error that
     * prints both tables with + and - markers: far easier to read than an
     * assertEquals on two lists.
     */
    @Then("the lesson titles are:")
    public void theLessonTitlesAre(DataTable expected) {
        List<List<String>> actual = cards.stream().map(c -> List.of(c.title())).toList();
        expected.diff(DataTable.create(actual));
    }

    @Given("the levels on offer are:")
    public void theLevelsOnOfferAre(List<Difficulty> offered) {
        levels = List.copyOf(offered);
    }

    @Then("{int} levels are on offer and the highest rank is {int}")
    public void levelsAreOnOffer(int count, int highestRank) {
        assertAll(
                () -> assertEquals(count, levels.size()),
                () -> assertEquals(highestRank, levels.stream()
                        .max(Comparator.comparingInt(Difficulty::rank))
                        .orElseThrow()
                        .rank()));
    }

    @Given("the raw timetable:")
    public void theRawTimetable(DataTable table) {
        timetable = table;
    }

    @Then("the timetable has {int} lessons and {string} teaches {string}")
    public void theTimetableHasLessons(int lessons, String day, String topic) {
        List<Map<String, String>> rows = timetable.asMaps();
        assertAll(
                () -> assertEquals(lessons + 1, timetable.height(), "height counts the header row"),
                () -> assertEquals(List.of("day", "topic"), timetable.row(0)),
                () -> assertEquals(lessons, rows.size()),
                () -> assertEquals(topic, rows.stream()
                        .filter(row -> day.equals(row.get("day")))
                        .findFirst()
                        .orElseThrow()
                        .get("topic")));
    }
}
