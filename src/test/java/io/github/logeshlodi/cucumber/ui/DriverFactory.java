package io.github.logeshlodi.cucumber.ui;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

/**
 * Builds a WebDriver from configuration, so no step or page ever says
 * {@code new ChromeDriver()}: the Factory pattern.
 *
 * <p>Settings come from system properties (pass them with {@code -D} on the
 * Maven command line). Environment variables with the same meaning are read
 * too, which suits CI and Docker:
 * <ul>
 *   <li>{@code cucumber.ui.browser} / {@code UI_BROWSER}: chrome (default), firefox or edge</li>
 *   <li>{@code cucumber.ui.headless} / {@code UI_HEADLESS}: true (default) or false</li>
 *   <li>{@code cucumber.ui.remote.url} / {@code SELENIUM_REMOTE_URL}: a Selenium Grid URL; blank runs locally</li>
 * </ul>
 * Locally, Selenium Manager downloads a matching driver, so there is no
 * WebDriverManager dependency and no driver binary in the repository.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        BrowserType browser = BrowserType.from(setting("cucumber.ui.browser", "UI_BROWSER", "chrome"));
        boolean headless = Boolean.parseBoolean(setting("cucumber.ui.headless", "UI_HEADLESS", "true"));
        String remoteUrl = setting("cucumber.ui.remote.url", "SELENIUM_REMOTE_URL", "");

        MutableCapabilities options = browser.options(headless);
        WebDriver driver = remoteUrl.isBlank() ? browser.local(options) : remote(remoteUrl, options);

        // Explicit waits only: an implicit wait mixed with explicit waits makes timeouts unpredictable.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        return driver;
    }

    private static WebDriver remote(String url, MutableCapabilities options) {
        try {
            return new RemoteWebDriver(URI.create(url).toURL(), options);
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid Selenium Grid URL: " + url, e);
        }
    }

    static String setting(String property, String environmentVariable, String fallback) {
        String value = System.getProperty(property);
        if (value == null || value.isBlank()) {
            value = System.getenv(environmentVariable);
        }
        return value == null || value.isBlank() ? fallback : value;
    }
}
