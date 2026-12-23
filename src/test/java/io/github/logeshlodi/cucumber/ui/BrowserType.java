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
            return options;
        }

        @Override
        WebDriver local(MutableCapabilities options) {
            return new EdgeDriver((EdgeOptions) options);
        }
    };

    public abstract MutableCapabilities options(boolean headless);

    abstract WebDriver local(MutableCapabilities options);

    public static BrowserType from(String name) {
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unknown browser '" + name + "'. Use chrome, firefox or edge.", e);
        }
    }
}
