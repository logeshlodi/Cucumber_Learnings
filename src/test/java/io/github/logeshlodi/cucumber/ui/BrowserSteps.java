package io.github.logeshlodi.cucumber.ui;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BrowserSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before(value = "@ui", name = "Start browser")
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("cucumber.ui.headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,1000", "--no-sandbox", "--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After(value = "@ui", name = "Close browser")
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("the Selenium sample web form")
    public void theSeleniumSampleWebForm() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-text")));
    }

    @When("I submit the web form with {string}")
    public void iSubmitTheWebFormWith(String value) {
        driver.findElement(By.name("my-text")).sendKeys(value);
        driver.findElement(By.cssSelector("button")).click();
    }

    @Then("the web form confirms receipt")
    public void theWebFormConfirmsReceipt() {
        assertTrue(wait.until(ExpectedConditions.textToBe(By.id("message"), "Received!")));
    }
}
