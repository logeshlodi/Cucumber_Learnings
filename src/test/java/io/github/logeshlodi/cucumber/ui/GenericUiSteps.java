package io.github.logeshlodi.cucumber.ui;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Lesson 11: a small library of generic, reusable UI steps.
 *
 * <p>Many teams start with steps like "I type X into the Y field" and "I click the Z button".
 * One library of them can drive any page, and testers can write new scenarios without new Java.
 * This class shows that style honestly, so lesson 11 can compare it with business-language steps.
 *
 * <p>How it finds elements: the name in the step is the element's {@code data-test} attribute,
 * so "the username field" is {@code [data-test='username']}. One rule, no locators in features.
 *
 * <p>The cost of this style (see 11-step-styles/02-business-language.feature): a scenario becomes
 * a click-by-click script. It says <em>how</em>, not <em>what</em>, so a product owner cannot read
 * the rule in it, and a page redesign breaks every scenario instead of one Page Object.
 *
 * <p>Idea from the bookmarked selenium-cucumber project (predefined generic steps, MIT licence),
 * written fresh here with Cucumber Expressions and data-test locators.
 */
public class GenericUiSteps {

    private final BrowserSession session;

    public GenericUiSteps(BrowserSession session) {
        this.session = session;
    }

    @Given("I open the practice site")
    public void iOpenThePracticeSite() {
        session.driver().get(PracticeSite.baseUrl());
    }

    @When("I type {string} into the {string} field")
    public void iTypeIntoTheField(String text, String field) {
        WebElement element = visible(field);
        element.clear();
        element.sendKeys(text);
    }

    @When("I click the {string} button")
    public void iClickTheButton(String button) {
        session.await().until(ExpectedConditions.elementToBeClickable(byDataTest(button))).click();
    }

    @Then("the {string} element shows {string}")
    public void theElementShows(String name, String expected) {
        assertEquals(expected, visible(name).getText().trim());
    }

    @Then("I see {int} {string} elements")
    public void iSeeElements(int count, String name) {
        session.await().until(ExpectedConditions.numberOfElementsToBe(byDataTest(name), count));
    }

    private WebElement visible(String name) {
        return session.await().until(ExpectedConditions.visibilityOfElementLocated(byDataTest(name)));
    }

    private static By byDataTest(String name) {
        return By.cssSelector("[data-test='" + name + "']");
    }
}
