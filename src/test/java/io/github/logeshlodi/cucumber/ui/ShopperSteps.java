package io.github.logeshlodi.cucumber.ui;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.ui.pages.DashboardPage;
import io.github.logeshlodi.cucumber.ui.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Lesson 11, part 2: business-language steps. Each step names a goal ("a standard shopper is
 * signed in") and the Page Objects know the clicks. The shopper accounts are the practice
 * shop's published demo users, kept here so no feature file repeats them.
 */
public class ShopperSteps {

    private static final String DEMO_PASSWORD = "secret_sauce";

    private final LoginPage loginPage;
    private DashboardPage dashboard;

    public ShopperSteps(BrowserSession session) {
        this.loginPage = new LoginPage(session);
    }

    @Given("a standard shopper is signed in")
    public void aStandardShopperIsSignedIn() {
        dashboard = loginPage.open(PracticeSite.baseUrl()).signInAs("standard_user", DEMO_PASSWORD);
    }

    @When("a locked-out shopper tries to sign in")
    public void aLockedOutShopperTriesToSignIn() {
        loginPage.open(PracticeSite.baseUrl()).enterCredentials("locked_out_user", DEMO_PASSWORD).submit();
    }

    @Then("they see the product list with {int} products")
    public void theySeeTheProductList(int count) {
        assertEquals("Products", dashboard.title());
        assertEquals(count, dashboard.products().size());
    }

    @Then("they are told their account is locked")
    public void theyAreToldTheirAccountIsLocked() {
        assertEquals("Epic sadface: Sorry, this user has been locked out.", loginPage.errorMessage());
    }
}
