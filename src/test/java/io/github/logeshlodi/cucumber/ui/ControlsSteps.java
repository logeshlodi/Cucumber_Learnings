package io.github.logeshlodi.cucumber.ui;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Lesson 13: step definitions for every common control, on three live practice sites:
 * Selenium's hosted web form, the-internet.herokuapp.com and the jQuery UI demos.
 *
 * <p>Each step says what the user does; the method shows how Selenium does it. Where a control
 * needs a trick (a colour picker, a frame inside a frame, a dialog, a shadow root, a hover, a
 * slider), the comment says why. The browser comes from the shared {@link BrowserSession}, so
 * {@link UiHooks} attaches a screenshot to the report when a scenario fails.
 *
 * <p>The features are tagged {@code @ui @external}: they need the internet, so the default build
 * leaves them out and the "Live UI lessons" workflow ({@code -Pui}) runs them.
 */
public class ControlsSteps {

    private static final String WEB_FORM = "https://www.selenium.dev/selenium/web/web-form.html";
    private static final String THE_INTERNET = "https://the-internet.herokuapp.com/";
    private static final String JQUERY_UI = "https://jqueryui.com/resources/demos/";

    private final BrowserSession session;
    private Scenario scenario;
    private String alertText;
    private int paragraphsAtStart;
    private int screenshots;
    private String firstWindow;
    private WebElement hoveredFigure;

    public ControlsSteps(BrowserSession session) {
        this.session = session;
    }

    @Before("@ui")
    public void rememberScenario(Scenario current) {
        this.scenario = current;
    }

    // ---- Part 1: Selenium's web form -------------------------------------------------------

    @Given("the Selenium web form is open")
    public void theSeleniumWebFormIsOpen() {
        driver().get(WEB_FORM);
        visible(By.name("my-text"));
    }

    @When("I fill in the web form:")
    public void iFillInTheWebForm(DataTable fields) {
        for (Map<String, String> row : fields.asMaps()) {
            String value = row.get("value");
            switch (row.get("field")) {
                case "text" -> type(By.name("my-text"), value);
                case "password" -> type(By.name("my-password"), value);
                case "text area" -> type(By.name("my-textarea"), value);
                // A native <select>: Selenium's Select class picks by visible text, value or index.
                case "select" -> new Select(visible(By.name("my-select"))).selectByVisibleText(value);
                // A datalist only suggests: typing the value is what a user does.
                case "datalist" -> type(By.name("my-datalist"), value);
                // The colour dialog belongs to the browser, not the page: set the value and fire the events.
                case "colour" -> setValueWithScript(visible(By.name("my-colors")), value);
                case "date" -> {
                    type(By.name("my-date"), value);
                    // The page's calendar pops up over the form; Escape closes it.
                    visible(By.name("my-date")).sendKeys(Keys.ESCAPE);
                }
                default -> throw new IllegalArgumentException("No such field in the web form: " + row.get("field"));
            }
        }
    }

    @When("I move the range slider {int} steps to the right")
    public void iMoveTheRangeSlider(int steps) {
        WebElement slider = visible(By.name("my-range"));
        for (int i = 0; i < steps; i++) {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }
    }

    @When("I tick the default checkbox and choose the default radio button")
    public void iTickTheDefaultCheckboxAndChooseTheDefaultRadioButton() {
        WebElement checkbox = visible(By.id("my-check-2"));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
        visible(By.id("my-radio-2")).click();
    }

    @Then("the web form holds:")
    public void theWebFormHolds(DataTable fields) {
        Map<String, String> names = Map.of("text", "my-text", "text area", "my-textarea", "select", "my-select",
                "datalist", "my-datalist", "colour", "my-colors", "date", "my-date", "range", "my-range");
        for (Map<String, String> row : fields.asMaps()) {
            String name = names.get(row.get("field"));
            assertNotNull(name, "No such field in the web form: " + row.get("field"));
            // getDomProperty("value") is what the field holds now; getDomAttribute is what the HTML said.
            assertEquals(row.get("value"), driver().findElement(By.name(name)).getDomProperty("value"), row.get("field"));
        }
    }

    @Then("both checkboxes are ticked and the default radio button is chosen")
    public void bothCheckboxesAreTickedAndTheDefaultRadioButtonIsChosen() {
        assertTrue(driver().findElement(By.id("my-check-1")).isSelected());
        assertTrue(driver().findElement(By.id("my-check-2")).isSelected());
        assertTrue(driver().findElement(By.id("my-radio-2")).isSelected());
        assertFalse(driver().findElement(By.id("my-radio-1")).isSelected(), "radio buttons in a group exclude each other");
    }

    @When("I send the web form")
    public void iSendTheWebForm() {
        driver().findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("the page confirms {string} with {string}")
    public void thePageConfirms(String heading, String message) {
        assertEquals(heading, visible(By.tagName("h1")).getText().strip());
        assertEquals(message, visible(By.id("message")).getText().strip());
    }

    @Then("the disabled input cannot be used")
    public void theDisabledInputCannotBeUsed() {
        assertFalse(visible(By.name("my-disabled")).isEnabled());
    }

    @Then("the read-only input keeps {string} after I type into it")
    public void theReadOnlyInputKeeps(String value) {
        WebElement readOnly = visible(By.name("my-readonly"));
        readOnly.sendKeys("changed?");
        assertEquals(value, readOnly.getDomProperty("value"));
    }

    // ---- Part 2: the-internet ----------------------------------------------------------------

    @Given("the-internet's {string} page is open")
    public void theInternetPageIsOpen(String path) {
        driver().get(THE_INTERNET + path);
        // Every page has a #content area, except the frame set of nested_frames.
        session.await().until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#content, frameset")));
    }

    @When("I tick checkbox {int} and untick checkbox {int}")
    public void iTickAndUntick(int tick, int untick) {
        setChecked(checkbox(tick), true);
        setChecked(checkbox(untick), false);
    }

    @Then("checkbox {int} is ticked and checkbox {int} is not")
    public void checkboxIsTickedAndCheckboxIsNot(int ticked, int unticked) {
        assertTrue(checkbox(ticked).isSelected());
        assertFalse(checkbox(unticked).isSelected());
    }

    @When("I choose {string} from the drop-down")
    public void iChooseFromTheDropDown(String option) {
        new Select(visible(By.id("dropdown"))).selectByVisibleText(option);
    }

    @Then("the drop-down shows {string}")
    public void theDropDownShows(String option) {
        assertEquals(option, new Select(visible(By.id("dropdown"))).getFirstSelectedOption().getText());
    }

    @When("I press {string} and accept the dialog")
    public void iPressAndAcceptTheDialog(String button) {
        iPress(button);
        dialog().accept();
    }

    @When("I press {string} and dismiss the dialog")
    public void iPressAndDismissTheDialog(String button) {
        iPress(button);
        dialog().dismiss();
    }

    @When("I press {string} and type {string} into the dialog")
    public void iPressAndTypeIntoTheDialog(String button, String text) {
        iPress(button);
        Alert prompt = dialog();
        prompt.sendKeys(text);
        prompt.accept();
    }

    @Then("the result says {string}")
    public void theResultSays(String expected) {
        assertTrue(session.await().until(ExpectedConditions.textToBe(By.id("result"), expected)));
    }

    @When("I right-click the hot spot")
    public void iRightClickTheHotSpot() {
        new Actions(driver()).contextClick(visible(By.id("hot-spot"))).perform();
        Alert alert = dialog();
        alertText = alert.getText();
        alert.accept();
    }

    @Then("an alert says {string}")
    public void anAlertSays(String expected) {
        assertEquals(expected, alertText);
    }

    @When("I press the {string} key in the field")
    public void iPressTheKeyInTheField(String key) {
        // Not Enter: Enter in this page's one-field form submits it and reloads the page.
        CharSequence keys = switch (key) {
            case "Escape" -> Keys.ESCAPE;
            case "Space" -> Keys.SPACE;
            default -> key;
        };
        visible(By.id("target")).sendKeys(keys);
    }

    @When("I hover over picture {int}")
    public void iHoverOverPicture(int number) {
        // The caption is hidden by CSS :hover, so only a real mouse move shows it.
        hoveredFigure = driver().findElements(By.cssSelector(".figure")).get(number - 1);
        new Actions(driver()).moveToElement(hoveredFigure.findElement(By.tagName("img"))).perform();
    }

    @Then("its caption says {string}")
    public void itsCaptionSays(String expected) {
        WebElement caption = session.await().until(ExpectedConditions.visibilityOf(
                hoveredFigure.findElement(By.cssSelector(".figcaption h5"))));
        assertEquals(expected, caption.getText().strip());
    }

    @Then("the middle frame says {string} and the bottom frame says {string}")
    public void theFramesSay(String middle, String bottom) {
        // Step into the outer frame, then the inner one; defaultContent() goes back to the page itself.
        driver().switchTo().frame("frame-top").switchTo().frame("frame-middle");
        assertEquals(middle, visible(By.id("content")).getText().strip());
        driver().switchTo().defaultContent().switchTo().frame("frame-bottom");
        assertEquals(bottom, visible(By.tagName("body")).getText().strip());
        driver().switchTo().defaultContent();
    }

    @When("I open {string} in its new window")
    public void iOpenInItsNewWindow(String link) {
        firstWindow = driver().getWindowHandle();
        visible(By.linkText(link)).click();
        session.await().until(ExpectedConditions.numberOfWindowsToBe(2));
        String other = driver().getWindowHandles().stream().filter(h -> !h.equals(firstWindow)).findFirst().orElseThrow();
        driver().switchTo().window(other);
    }

    @Then("the new window's heading is {string}")
    public void theNewWindowsHeadingIs(String expected) {
        assertEquals(expected, visible(By.tagName("h3")).getText().strip());
    }

    @Then("after closing it I am back on {string}")
    public void afterClosingItIAmBackOn(String heading) {
        driver().close();
        driver().switchTo().window(firstWindow);
        assertEquals(heading, visible(By.tagName("h3")).getText().strip());
    }

    @Then("the first custom paragraph has a shadow root with a slot named {string}")
    public void theFirstCustomParagraphHasAShadowRoot(String slot) {
        // getShadowRoot() opens an open shadow root; CSS inside it works, XPath does not.
        SearchContext shadow = visible(By.tagName("my-paragraph")).getShadowRoot();
        assertEquals(slot, shadow.findElement(By.cssSelector("slot")).getDomAttribute("name"));
    }

    @When("I press the right arrow {int} times on the slider")
    public void iPressTheRightArrowOnTheSlider(int times) {
        WebElement slider = visible(By.cssSelector("input[type='range']"));
        for (int i = 0; i < times; i++) {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }
    }

    @Then("the slider shows {string}")
    public void theSliderShows(String expected) {
        assertTrue(session.await().until(ExpectedConditions.textToBe(By.id("range"), expected)));
    }

    @When("I press {string}")
    public void iPress(String text) {
        By control = By.xpath("//button[normalize-space()='" + text + "'] | //a[normalize-space()='" + text + "']");
        session.await().until(ExpectedConditions.elementToBeClickable(control)).click();
    }

    @Then("{string} appears within {int} seconds")
    public void appearsWithinSeconds(String text, int seconds) {
        // One longer wait for one slow step, instead of a longer wait everywhere.
        new WebDriverWait(driver(), Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='finish']/h4[text()='" + text + "']")));
    }

    @Then("the message says {string} and the checkbox is gone")
    public void theMessageSaysAndTheCheckboxIsGone(String message) {
        assertTrue(session.await().until(ExpectedConditions.textToBe(By.id("message"), message)));
        assertTrue(driver().findElements(By.id("checkbox")).isEmpty());
    }

    @Then("I can type {string} into the text field")
    public void iCanTypeIntoTheTextField(String text) {
        WebElement field = session.await().until(ExpectedConditions.elementToBeClickable(By.cssSelector("#input-example input")));
        field.sendKeys(text);
        assertEquals(text, field.getDomProperty("value"));
    }

    @When("I add {int} elements and delete {int}")
    public void iAddElementsAndDelete(int added, int deleted) {
        for (int i = 0; i < added; i++) {
            iPress("Add Element");
        }
        for (int i = 0; i < deleted; i++) {
            driver().findElements(By.cssSelector(".added-manually")).getFirst().click();
        }
    }

    @Then("{int} {string} buttons are left")
    public void buttonsAreLeft(int count, String text) {
        session.await().until(ExpectedConditions.numberOfElementsToBe(
                By.xpath("//div[@id='elements']/button[normalize-space()='" + text + "']"), count));
    }

    @Then("{int} of the {int} images are broken")
    public void imagesAreBroken(int broken, int total) {
        List<WebElement> images = driver().findElements(By.cssSelector(".example img"));
        assertEquals(total, images.size());
        // A picture that failed to load has a naturalWidth of 0.
        long zero = images.stream().filter(img -> "0".equals(img.getDomProperty("naturalWidth"))).count();
        assertEquals(broken, zero);
    }

    @Then("the-internet's {string} answers {int} without following redirects")
    public void theInternetAnswers(String path, int status) throws IOException, InterruptedException {
        // A broken link is one whose address answers an error: ask for it without a browser.
        try (HttpClient http = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NEVER).build()) {
            HttpResponse<Void> response = http.send(HttpRequest.newBuilder(URI.create(THE_INTERNET + path)).build(),
                    HttpResponse.BodyHandlers.discarding());
            assertEquals(status, response.statusCode(), path);
        }
    }

    @When("I sort the second table by {string}")
    public void iSortTheSecondTableBy(String column) {
        visible(By.xpath("//table[@id='table2']//th[normalize-space()='" + column + "']")).click();
    }

    @Then("its last names are in alphabetical order")
    public void itsLastNamesAreInAlphabeticalOrder() {
        session.await().until(d -> {
            List<String> names = d.findElements(By.cssSelector("#table2 tbody td.last-name")).stream().map(WebElement::getText).toList();
            return names.equals(names.stream().sorted().toList());
        });
    }

    @When("I scroll to the end of the page until more paragraphs load")
    public void iScrollToTheEndOfThePage() {
        session.await().until(d -> !d.findElements(By.cssSelector(".jscroll-added")).isEmpty());
        paragraphsAtStart = driver().findElements(By.cssSelector(".jscroll-added")).size();
        // Scroll on every try: the page loads more only when a scroll comes near the end.
        session.await().until(d -> {
            ((JavascriptExecutor) d).executeScript("window.scrollTo(0, document.body.scrollHeight)");
            return d.findElements(By.cssSelector(".jscroll-added")).size() > paragraphsAtStart;
        });
    }

    @Then("there are more paragraphs than at the start")
    public void thereAreMoreParagraphsThanAtTheStart() {
        assertTrue(driver().findElements(By.cssSelector(".jscroll-added")).size() > paragraphsAtStart);
    }

    @Then("a modal titled {string} opens by itself")
    public void aModalTitledOpensByItself(String title) {
        WebElement modal = visible(By.id("modal"));
        // getText() returns the text as shown, and CSS shows this title in capitals.
        assertEquals(title.toUpperCase(Locale.ROOT), modal.findElement(By.cssSelector(".modal-title")).getText().strip().toUpperCase(Locale.ROOT));
    }

    @When("I close the modal")
    public void iCloseTheModal() {
        // The modal fades in; clicking Close while it moves can miss, so try again until it is gone.
        session.await().until(d -> {
            d.findElement(By.xpath("//div[@id='modal']//div[@class='modal-footer']/p[text()='Close']")).click();
            return !d.findElement(By.id("modal")).isDisplayed();
        });
    }

    @Then("the modal is gone")
    public void theModalIsGone() {
        assertTrue(session.await().until(ExpectedConditions.invisibilityOfElementLocated(By.id("modal"))));
    }

    @When("I open the-internet's {string} as {string} with password {string}")
    public void iOpenWithBasicAuth(String path, String user, String password) {
        // The login popup is the browser's, not the page's: put the login the page documents in the address.
        driver().get(THE_INTERNET.replace("https://", "https://" + user + ":" + password + "@") + path);
    }

    @Then("the page says {string}")
    public void thePageSays(String text) {
        assertTrue(visible(By.id("content")).getText().contains(text), "the page does not say: " + text);
    }

    @When("I log in as {string} with password {string}")
    public void iLogInAs(String user, String password) {
        type(By.id("username"), user);
        type(By.id("password"), password);
        driver().findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("the flash message says {string}")
    public void theFlashMessageSays(String text) {
        session.await().until(ExpectedConditions.textToBePresentInElementLocated(By.id("flash"), text));
    }

    @When("I upload a file named {string}")
    public void iUploadAFileNamed(String name) {
        Path file;
        try {
            file = Files.createTempDirectory("cucumber-upload").resolve(name);
            Files.writeString(file, "practice upload");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        // A file input takes a path through sendKeys; the browser's file dialog never opens.
        driver().findElement(By.id("file-upload")).sendKeys(file.toAbsolutePath().toString());
        driver().findElement(By.id("file-submit")).click();
    }

    @Then("the page lists {string} as uploaded")
    public void thePageListsAsUploaded(String name) {
        assertEquals("File Uploaded!", visible(By.tagName("h3")).getText().strip());
        assertEquals(name, visible(By.id("uploaded-files")).getText().strip());
    }

    @Given("the browser reports the location {double}, {double}")
    public void theBrowserReportsTheLocation(double latitude, double longitude) {
        // The permission popup is the browser's, so replace the page's location API with a fixed answer.
        ((JavascriptExecutor) driver()).executeScript(
                "const [lat, lon] = arguments;"
                        + "navigator.geolocation.getCurrentPosition = (ok) => ok({ coords: { latitude: lat, longitude: lon } });",
                latitude, longitude);
    }

    @Then("the page shows latitude {string} and longitude {string}")
    public void thePageShowsLatitudeAndLongitude(String latitude, String longitude) {
        assertEquals(latitude, visible(By.id("lat-value")).getText().strip());
        assertEquals(longitude, visible(By.id("long-value")).getText().strip());
    }

    // ---- Part 3: jQuery UI demos ---------------------------------------------------------------

    @Given("the jQuery UI demo {string} is open")
    public void theJqueryUiDemoIsOpen(String path) {
        driver().get(JQUERY_UI + path);
    }

    @When("I open the date picker and pick day {int}")
    public void iOpenTheDatePickerAndPickDay(int day) {
        visible(By.id("datepicker")).click();
        visible(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//a[text()='" + day + "']")).click();
    }

    @Then("the date field shows a date on the 15th")
    public void theDateFieldShowsADateOnThe15th() {
        String value = driver().findElement(By.id("datepicker")).getDomProperty("value");
        assertTrue(value != null && value.matches("\\d{2}/15/\\d{4}"), "date was " + value);
    }

    @When("I type {string} and pick {string} from the suggestions")
    public void iTypeAndPickFromTheSuggestions(String typed, String suggestion) {
        visible(By.id("tags")).sendKeys(typed);
        visible(By.xpath("//ul[contains(@class,'ui-autocomplete')]//div[text()='" + suggestion + "']")).click();
    }

    @Then("the field holds {string}")
    public void theFieldHolds(String expected) {
        assertEquals(expected, driver().findElement(By.id("tags")).getDomProperty("value"));
    }

    @When("I open the speed menu and pick {string}")
    public void iOpenTheSpeedMenuAndPick(String option) {
        // The real <select> is hidden; jQuery UI shows a span and a list instead, so Select cannot drive it.
        visible(By.id("speed-button")).click();
        visible(By.xpath("//ul[@id='speed-menu']//div[text()='" + option + "']")).click();
    }

    @Then("the speed menu shows {string}")
    public void theSpeedMenuShows(String option) {
        assertEquals(option, visible(By.cssSelector("#speed-button .ui-selectmenu-text")).getText().strip());
    }

    @When("I hover over the menu item {string}")
    public void iHoverOverTheMenuItem(String item) {
        new Actions(driver()).moveToElement(visible(menuItem(item))).perform();
    }

    @Then("the menu item {string} is shown")
    public void theMenuItemIsShown(String item) {
        visible(menuItem(item));
    }

    @When("I hover over the age field")
    public void iHoverOverTheAgeField() {
        new Actions(driver()).moveToElement(visible(By.id("age"))).perform();
    }

    @Then("a tooltip says {string}")
    public void aTooltipSays(String text) {
        // The mouse may cross another element with a tooltip on its way, so wait for the one with this text.
        session.await().until(d -> d.findElements(By.cssSelector(".ui-tooltip")).stream()
                .anyMatch(tip -> tip.isDisplayed() && tip.getText().strip().equals(text)));
    }

    @Then("a modal dialog titled {string} is shown")
    public void aModalDialogTitledIsShown(String title) {
        assertEquals(title, visible(By.cssSelector(".ui-dialog .ui-dialog-title")).getText().strip());
        assertTrue(visible(By.cssSelector(".ui-widget-overlay")).isDisplayed(), "a modal dialog covers the page behind it");
    }

    @When("I press {string} in the dialog")
    public void iPressInTheDialog(String button) {
        visible(By.xpath("//div[contains(@class,'ui-dialog-buttonset')]/button[text()='" + button + "']")).click();
    }

    @Then("the dialog is closed")
    public void theDialogIsClosed() {
        assertTrue(session.await().until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ui-dialog"))));
    }

    @When("I drag the small box onto the target")
    public void iDragTheSmallBoxOntoTheTarget() {
        // jQuery UI drags with mouse events, which Selenium's Actions sends. (HTML5 drag and drop does not
        // react to them; see learn-selenium-java for that case.)
        new Actions(driver()).dragAndDrop(visible(By.id("draggable")), visible(By.id("droppable"))).perform();
    }

    @Then("the target says {string}")
    public void theTargetSays(String text) {
        assertTrue(session.await().until(ExpectedConditions.textToBePresentInElementLocated(By.id("droppable"), text)));
    }

    // ---- Part 4: cookies, local storage and screenshots ---------------------------------------

    @When("I add the cookie {string} with the value {string}")
    public void iAddTheCookie(String name, String value) {
        driver().manage().addCookie(new Cookie(name, value));
    }

    @Then("the browser has the cookie {string} with the value {string}")
    public void theBrowserHasTheCookie(String name, String value) {
        Cookie cookie = driver().manage().getCookieNamed(name);
        assertNotNull(cookie, "no cookie " + name);
        assertEquals(value, cookie.getValue());
    }

    @When("I delete the cookie {string}")
    public void iDeleteTheCookie(String name) {
        driver().manage().deleteCookieNamed(name);
    }

    @Then("the browser has no cookie {string}")
    public void theBrowserHasNoCookie(String name) {
        assertNull(driver().manage().getCookieNamed(name));
    }

    @When("I store {string} under {string} in local storage")
    public void iStoreInLocalStorage(String value, String key) {
        // Selenium has no local storage command, so a short script does it.
        ((JavascriptExecutor) driver()).executeScript("localStorage.setItem(arguments[0], arguments[1])", key, value);
    }

    @When("I reload the page")
    public void iReloadThePage() {
        driver().navigate().refresh();
        visible(By.tagName("body"));
    }

    @Then("local storage still holds {string} under {string}")
    public void localStorageStillHolds(String value, String key) {
        assertEquals(value, ((JavascriptExecutor) driver()).executeScript("return localStorage.getItem(arguments[0])", key));
    }

    @When("I attach a screenshot of the page and of the text field")
    public void iAttachAScreenshotOfThePageAndOfTheTextField() {
        // Any WebDriver can take a picture of the page; a WebElement can take a picture of itself.
        byte[] page = ((TakesScreenshot) driver()).getScreenshotAs(OutputType.BYTES);
        scenario.attach(page, "image/png", "the web form");
        screenshots++;
        byte[] field = visible(By.name("my-text")).getScreenshotAs(OutputType.BYTES);
        scenario.attach(field, "image/png", "the text field");
        screenshots++;
    }

    @Then("the report has {int} screenshots for this scenario")
    public void theReportHasScreenshots(int count) {
        assertEquals(count, screenshots);
    }

    // ---- helpers --------------------------------------------------------------------------------

    private WebDriver driver() {
        return session.driver();
    }

    private WebElement visible(By locator) {
        return session.await().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void type(By locator, String text) {
        WebElement field = visible(locator);
        field.clear();
        field.sendKeys(text);
    }

    private Alert dialog() {
        return session.await().until(ExpectedConditions.alertIsPresent());
    }

    private WebElement checkbox(int number) {
        return visible(By.cssSelector("#checkboxes input:nth-of-type(" + number + ")"));
    }

    private static void setChecked(WebElement box, boolean checked) {
        if (box.isSelected() != checked) {
            box.click();
        }
    }

    private static By menuItem(String text) {
        return By.xpath("//ul[@id='menu']//div[@role='menuitem'][normalize-space()='" + text + "']");
    }

    private void setValueWithScript(WebElement element, String value) {
        ((JavascriptExecutor) driver()).executeScript(
                "arguments[0].value = arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
                        + "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                element, value);
    }
}
