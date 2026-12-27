package io.github.logeshlodi.cucumber.ui;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Locale;
import java.util.Map;

/**
 * The supported browsers, each knowing how to build its own options and
 * local driver: the Strategy pattern as an enum. Adding a browser means one
 * new constant, not another branch in every place that starts a driver.
 */
public enum BrowserType {

    CHROME {
        @Override
        public MutableCapabilities options(boolean headless) {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1440,1000", "--no-sandbox", "--disable-dev-shm-usage");
            options.setExperimentalOption("prefs", NO_PASSWORD_PROMPTS);
            return options;
        }

        @Override
        WebDriver local(MutableCapabilities options) {
            return new ChromeDriver((ChromeOptions) options);
        }
    },

    FIREFOX {
        @Override
        public MutableCapabilities options(boolean headless) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("-headless");
            }
            options.addArguments("-width=1440", "-height=1000");
            return options;
        }

        @Override
        WebDriver local(MutableCapabilities options) {
            return new FirefoxDriver((FirefoxOptions) options);
        }
    },

    EDGE {
        @Override
        public MutableCapabilities options(boolean headless) {
            EdgeOptions options = new EdgeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1440,1000");
            options.setExperimentalOption("prefs", NO_PASSWORD_PROMPTS);
            return options;
        }

        @Override
        WebDriver local(MutableCapabilities options) {
            return new EdgeDriver((EdgeOptions) options);
        }
    };

    /**
     * Added Dec 2026 for the live SauceDemo lesson: its public demo password is
     * on breach lists, so Chromium browsers may open a "change your password"
     * bubble over the page after sign-in. Turning off the password manager keeps
     * that bubble, and the save-password prompt, out of the way.
     */
    private static final Map<String, Object> NO_PASSWORD_PROMPTS = Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false,
            "profile.password_manager_leak_detection", false);

    public abstract MutableCapabilities options(boolean headless);

    abstract WebDriver local(MutableCapabilities options);

    public static BrowserType from(String name) {
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                    "Unknown browser '" + name + "'. Use chrome, firefox or edge.", exception);
        }
    }
}
