package io.github.logeshlodi.cucumber.ui;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.ui.pages.DashboardPage;
import io.github.logeshlodi.cucumber.ui.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Thin glue: each step is one call to a Page Object plus, for Then steps, one
 * assertion. Keeping assertions in steps (not in pages) lets the same page
 * serve positive and negative scenarios.
 */
public class PracticeSiteSteps {

    private final LoginPage loginPage;
    private DashboardPage dashboard;

    public PracticeSiteSteps(BrowserSession session) {
        this.loginPage = new LoginPage(session);
    }

    @Given("the practice site sign-in page is open")
    public void thePracticeSiteSignInPageIsOpen() {
        loginPage.open(PracticeSite.baseUrl());
    }

    @When("I sign in to the practice site as {string} with password {string}")
    public void iSignInAs(String username, String password) {
        dashboard = loginPage.signInAs(username, password);
    }

    @When("I try to sign in to the practice site as {string} with password {string}")
    public void iTryToSignInAs(String username, String password) {
        loginPage.enterCredentials(username, password).submit();
    }

    @Then("the dashboard welcomes {string}")
    public void theDashboardWelcomes(String name) {
        assertEquals(name, dashboard.welcomeName());
    }

    @Then("the dashboard lists these courses:")
    public void theDashboardListsTheseCourses(DataTable expected) {
        expected.diff(DataTable.create(dashboard.courses()));
    }

    @Then("the practice site shows the error {string}")
    public void thePracticeSiteShowsTheError(String message) {
        assertEquals(message, loginPage.errorMessage());
    }

    @When("I sign out of the practice site")
    public void iSignOutOfThePracticeSite() {
        dashboard.signOut();
    }

    @Then("the practice site sign-in form is shown")
    public void thePracticeSiteSignInFormIsShown() {
        assertTrue(loginPage.isDisplayed());
    }
}
