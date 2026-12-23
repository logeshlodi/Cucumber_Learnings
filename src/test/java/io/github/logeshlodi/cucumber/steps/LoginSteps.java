package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.support.DemoLoginService;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Data table shapes, shown with one familiar flow.
 *
 * <ul>
 *   <li>{@code List<List<String>>}: no header, read by position.</li>
 *   <li>{@code List<Map<String, String>>}: header row gives the keys.</li>
 *   <li>{@code Map<String, String>}: two columns read as key/value.</li>
 *   <li>{@code List<String>}: one column of values.</li>
 * </ul>
 *
 * <p>An empty cell in a table arrives as {@code null}, which is why the
 * service treats null and blank the same way.
 */
public class LoginSteps {

    private final DemoLoginService login;

    public LoginSteps(DemoLoginService login) {
        this.login = login;
    }

    @Given("the demo login page is open")
    public void theDemoLoginPageIsOpen() {
        login.openLoginPage();
    }

    @When("I sign in with these credentials:")
    public void iSignInWithTheseCredentials(List<List<String>> rows) {
        List<String> firstRow = rows.getFirst();
        login.signIn(firstRow.get(0), firstRow.get(1));
    }

    @When("I sign in with these named credentials:")
    public void iSignInWithTheseNamedCredentials(List<Map<String, String>> rows) {
        Map<String, String> firstRow = rows.getFirst();
        login.signIn(firstRow.get("username"), firstRow.get("password"));
    }

    @When("I sign in with this form:")
    public void iSignInWithThisForm(Map<String, String> form) {
        login.signIn(form.get("username"), form.get("password"));
    }

    @When("I try to sign in with only these values:")
    public void iTryToSignInWithOnlyTheseValues(List<String> values) {
        login.signIn(values.getFirst(), values.size() > 1 ? values.get(1) : null);
    }

    @When("I sign in as {string} with password {string}")
    public void iSignInAsWithPassword(String username, String password) {
        login.signIn(username, password);
    }

    @Then("I see the dashboard")
    public void iSeeTheDashboard() {
        assertEquals(DemoLoginService.DASHBOARD, login.result());
    }

    @Then("I see the error {string}")
    public void iSeeTheError(String message) {
        assertEquals(message, login.result());
    }

    @Then("the login result is {string}")
    public void theLoginResultIs(String expected) {
        assertEquals(expected, login.result());
    }
}
