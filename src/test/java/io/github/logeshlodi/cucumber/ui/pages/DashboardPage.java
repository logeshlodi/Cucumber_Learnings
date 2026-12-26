package io.github.logeshlodi.cucumber.ui.pages;

import io.github.logeshlodi.cucumber.ui.BrowserSession;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for the product list shown after a successful sign-in.
 *
 * <p>Changed Dec 2026: it now models SauceDemo's inventory page (title,
 * product rows, and Logout inside the side menu) instead of the old local
 * course table, so the lesson runs on a live site. Opening the menu slides it
 * in, so sign-out waits for the link to be clickable: a real reason for an
 * explicit wait.
 */
public final class DashboardPage {

    private static final By TITLE = By.cssSelector("[data-test='title']");
    private static final By PRODUCT_ROWS = By.cssSelector("[data-test='inventory-item']");
    private static final By PRODUCT_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By PRODUCT_PRICE = By.cssSelector("[data-test='inventory-item-price']");
    // SauceDemo gives the menu button an id but no data-test attribute, so the id is the next-best locator.
    private static final By MENU = By.id("react-burger-menu-btn");
    private static final By SIGN_OUT = By.cssSelector("[data-test='logout-sidebar-link']");

    private final BrowserSession session;

    public DashboardPage(BrowserSession session) {
        this.session = session;
    }

    DashboardPage waitUntilLoaded() {
        session.await().until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }

    public String title() {
        return session.driver().findElement(TITLE).getText().trim();
    }

    /** Name and price of every product row, read as plain text for easy table comparison. */
    public List<List<String>> products() {
        return session.driver().findElements(PRODUCT_ROWS).stream()
                .map(row -> List.of(
                        row.findElement(PRODUCT_NAME).getText().trim(),
                        row.findElement(PRODUCT_PRICE).getText().trim()))
                .toList();
    }

    public LoginPage signOut() {
        session.driver().findElement(MENU).click();
        // While the live menu is still sliding in, another layer can take the click; retry until it lands.
        new WebDriverWait(session.driver(), Duration.ofSeconds(10))
                .ignoring(ElementClickInterceptedException.class)
                .ignoring(ElementNotInteractableException.class)
                .until(driver -> {
                    WebElement link = ExpectedConditions.elementToBeClickable(SIGN_OUT).apply(driver);
                    if (link == null) {
                        return false;
                    }
                    link.click();
                    return true;
                });
        LoginPage login = new LoginPage(session);
        login.isDisplayed();
        return login;
    }
}
