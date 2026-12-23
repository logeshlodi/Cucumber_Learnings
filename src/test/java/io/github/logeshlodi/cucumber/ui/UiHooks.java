package io.github.logeshlodi.cucumber.ui;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Browser clean-up for every {@code @ui} scenario.
 *
 * <p>On a failure the hook attaches a screenshot and the page URL to the
 * Cucumber report before quitting, so the HTML report shows what the browser
 * saw. The screenshot hook has the higher order, so it runs before the quit.
 */
public class UiHooks {

    private final BrowserSession session;

    public UiHooks(BrowserSession session) {
        this.session = session;
    }

    @After(value = "@ui", order = 100, name = "Attach screenshot on failure")
    public void attachScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed() && session.isStarted()) {
            scenario.log("Page at failure: " + session.driver().getCurrentUrl());
            byte[] png = ((TakesScreenshot) session.driver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", "screenshot-at-failure");
        }
    }

    @After(value = "@ui", order = 0, name = "Quit browser")
    public void quitBrowser() {
        session.quit();
    }
}
