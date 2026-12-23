package io.github.logeshlodi.cucumber.ui;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * One browser per scenario, shared by every step class and page object in
 * that scenario through PicoContainer constructor injection.
 *
 * <p>This replaces the classic {@code static WebDriver driver} or a
 * ThreadLocal driver holder. Because PicoContainer builds a new session for
 * each scenario, parallel scenarios each get their own browser with no
 * shared state to leak.
 */
public final class BrowserSession {

    private static final Duration DEFAULT_WAIT = Duration.ofSeconds(10);

    private WebDriver driver;
    private WebDriverWait wait;

    /** Starts the browser on first use, so non-UI scenarios never pay for one. */
    public WebDriver driver() {
        if (driver == null) {
            driver = DriverFactory.create();
            wait = new WebDriverWait(driver, DEFAULT_WAIT);
        }
        return driver;
    }

    public WebDriverWait await() {
        driver();
        return wait;
    }

    public boolean isStarted() {
        return driver != null;
    }

    public void quit() {
        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
        }
    }
}
