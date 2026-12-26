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
 *
 * <p>Changed Dec 2026: the site is SauceDemo by default (see
 * {@link PracticeSite#baseUrl()}), so the dashboard steps check its title and
 * product table instead of the old local welcome text and course table.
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

    @Then("the dashboard title is {string}")
    public void theDashboardTitleIs(String title) {
        assertEquals(title, dashboard.title());
    }

    @Then("the dashboard lists these products:")
    public void theDashboardListsTheseProducts(DataTable expected) {
        expected.diff(DataTable.create(dashboard.products()));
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
