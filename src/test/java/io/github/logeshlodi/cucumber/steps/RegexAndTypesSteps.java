package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.github.logeshlodi.cucumber.support.Difficulty;
import io.github.logeshlodi.cucumber.support.Money;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegexAndTypesSteps {

    private int coursePrice;
    private Money voucher;
    private Difficulty difficulty;

    /**
     * Two capture groups become two method arguments, and the method returns
     * one value. The name {@code money} is what steps write as {@code {money}}.
     */
    @ParameterType(name = "money", value = "(\\d+\\.\\d{2}) ([A-Z]{3})")
    public Money money(String amount, String currencyCode) {
        return new Money(new BigDecimal(amount), Currency.getInstance(currencyCode));
    }

    /**
     * A regular expression step. The ^ and $ anchors tell Cucumber this is a
     * regex, not a Cucumber Expression. Each group becomes an argument.
     */
    @Given("^the course \"([^\"]*)\" costs (\\d+) rupees$")
    public void theCourseCostsRupees(String course, int rupees) {
        coursePrice = rupees;
    }

    @Then("^the course price is (\\d+) rupees$")
    public void theCoursePriceIsRupees(int expected) {
        assertEquals(expected, coursePrice);
    }

    @Given("a voucher worth {money}")
    public void aVoucherWorth(Money money) {
        voucher = money;
    }

    @Then("the voucher is worth {bigdecimal} in {word}")
    public void theVoucherIsWorth(BigDecimal amount, String currencyCode) {
        // assertAll reports every failed check at once: JUnit's form of a soft assertion.
        assertAll(
                () -> assertEquals(0, amount.compareTo(voucher.amount())),
                () -> assertEquals(Currency.getInstance(currencyCode), voucher.currency()));
    }

    /** {@code {}} is the anonymous parameter: the default transformer makes it a Difficulty. */
    @Given("the lesson difficulty is {}")
    public void theLessonDifficultyIs(Difficulty value) {
        difficulty = value;
    }

    @Then("the difficulty rank is {int}")
    public void theDifficultyRankIs(int rank) {
        assertEquals(rank, difficulty.rank());
    }
}
