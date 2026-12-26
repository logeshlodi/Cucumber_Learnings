package io.github.logeshlodi.cucumber.ui;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The original external UI lesson, against Selenium's own hosted sample form.
 * It is tagged {@code @external}: the default verify and the offline
 * pull-request jobs leave it out, and the "Live UI lessons" workflow
 * ({@code -Pui}) runs it on the live page. The browser comes from the shared
 * {@link BrowserSession}, like the Page Object lesson.
 */
public class BrowserSteps {

    private static final String WEB_FORM = "https://www.selenium.dev/selenium/web/web-form.html";

    private final BrowserSession session;

    public BrowserSteps(BrowserSession session) {
        this.session = session;
    }

    @Given("the Selenium sample web form")
    public void theSeleniumSampleWebForm() {
        session.driver().get(WEB_FORM);
        session.await().until(ExpectedConditions.visibilityOfElementLocated(By.name("my-text")));
    }

    @When("I submit the web form with {string}")
    public void iSubmitTheWebFormWith(String value) {
        session.driver().findElement(By.name("my-text")).sendKeys(value);
        session.driver().findElement(By.cssSelector("button")).click();
    }

    @Then("the web form confirms receipt")
    public void theWebFormConfirmsReceipt() {
        assertTrue(session.await().until(ExpectedConditions.textToBe(By.id("message"), "Received!")));
    }
}
