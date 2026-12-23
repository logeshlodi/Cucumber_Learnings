package io.github.logeshlodi.cucumber.ui.pages;

import io.github.logeshlodi.cucumber.ui.BrowserSession;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/** Page Object for the dashboard shown after a successful sign-in. */
public final class DashboardPage {

    private static final By HEADING = By.cssSelector("[data-test='dashboard-heading']");
    private static final By WELCOME_NAME = By.cssSelector("[data-test='welcome-name']");
    private static final By COURSE_ROWS = By.cssSelector("[data-test='course-table'] tbody tr");
    private static final By SIGN_OUT = By.cssSelector("[data-test='logout-button']");

    private final BrowserSession session;

    public DashboardPage(BrowserSession session) {
        this.session = session;
    }

    DashboardPage waitUntilLoaded() {
        session.await().until(ExpectedConditions.visibilityOfElementLocated(HEADING));
        return this;
    }

    public String welcomeName() {
        return session.driver().findElement(WELCOME_NAME).getText();
    }

    /** First column of every course row, read as plain text for easy table comparison. */
    public List<List<String>> courses() {
        return session.driver().findElements(COURSE_ROWS).stream()
                .map(row -> row.findElements(By.tagName("td")).stream().map(WebElement::getText).toList())
                .toList();
    }

    public LoginPage signOut() {
        session.driver().findElement(SIGN_OUT).click();
        LoginPage login = new LoginPage(session);
        session.await().until(driver -> login.isDisplayed());
        return login;
    }
}
