package io.github.logeshlodi.cucumber.ui.pages;

import io.github.logeshlodi.cucumber.ui.BrowserSession;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for the practice shop's sign-in form (SauceDemo, or its bundled
 * mirror).
 *
 * <p>Locators stay private and steps call intent-level methods
 * ({@code signInAs}), so a markup change is fixed in one class. Locators use
 * {@code data-test} attributes, which survive styling changes far better
 * than XPath on layout. Methods that move to another page return that page:
 * a fluent API that reads like the user journey.
 *
 * <p>Changed Dec 2026: the locators now follow SauceDemo's live markup (its
 * error is {@code data-test="error"}), so the same class drives the live site
 * and the local mirror.
 */
public final class LoginPage {

    private static final By USERNAME = By.cssSelector("[data-test='username']");
    private static final By PASSWORD = By.cssSelector("[data-test='password']");
    private static final By SIGN_IN = By.cssSelector("[data-test='login-button']");
    private static final By ERROR = By.cssSelector("[data-test='error']");

    private final BrowserSession session;

    public LoginPage(BrowserSession session) {
        this.session = session;
    }

    public LoginPage open(String baseUrl) {
        session.driver().get(baseUrl);
        session.await().until(ExpectedConditions.visibilityOfElementLocated(USERNAME));
        return this;
    }

    public LoginPage enterCredentials(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        return this;
    }

    public DashboardPage signInAs(String username, String password) {
        enterCredentials(username, password).submit();
        return new DashboardPage(session).waitUntilLoaded();
    }

    public LoginPage submit() {
        session.driver().findElement(SIGN_IN).click();
        return this;
    }

    /** Waits for the error to appear, as a page that answers after a round trip needs. */
    public String errorMessage() {
        return session.await().until(ExpectedConditions.visibilityOfElementLocated(ERROR)).getText().trim();
    }

    /** Waits for the sign-in form, because after sign-out the page changes under the driver. */
    public boolean isDisplayed() {
        return session.await().until(ExpectedConditions.visibilityOfElementLocated(USERNAME)).isDisplayed();
    }

    private void type(By locator, String text) {
        WebElement field = session.driver().findElement(locator);
        field.clear();
        field.sendKeys(text == null ? "" : text);
    }
}
