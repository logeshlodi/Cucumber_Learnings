@ui @local
Feature: Page Object UI lesson on a practice shop
  By default this lesson runs on the public SauceDemo practice shop
  (https://www.saucedemo.com/), with the demo users that its own sign-in
  page prints. The @local tag means a small mirror of the same pages is also
  bundled in src/test/resources/practice-site/, so pull-request CI can run the
  lesson with a browser but no internet (-Pui-local sets cucumber.ui.site=local).
  Steps talk to Page Objects, never to locators. A failed scenario attaches a
  screenshot.

  # Changed Dec 2026: this lesson used to open only the bundled page, so no run
  # ever touched a live site. It now targets SauceDemo, a well-known practice
  # site that uses the same data-test locators, and the bundled page mirrors it.

  Background:
    Given the practice site sign-in page is open

  Scenario: Sign in and see the product table
    When I sign in to the practice site as "standard_user" with password "secret_sauce"
    Then the dashboard title is "Products"
    And the dashboard lists these products:
      | Sauce Labs Backpack               | $29.99 |
      | Sauce Labs Bike Light             | $9.99  |
      | Sauce Labs Bolt T-Shirt           | $15.99 |
      | Sauce Labs Fleece Jacket          | $49.99 |
      | Sauce Labs Onesie                 | $7.99  |
      | Test.allTheThings() T-Shirt (Red) | $15.99 |

  Scenario Outline: Show a clear error for a failed sign-in
    When I try to sign in to the practice site as "<username>" with password "<password>"
    Then the practice site shows the error "<error>"

    Examples:
      | username        | password     | error                                                                     |
      | standard_user   | wrong        | Epic sadface: Username and password do not match any user in this service |
      |                 | secret_sauce | Epic sadface: Username is required                                        |
      | standard_user   |              | Epic sadface: Password is required                                        |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |

  Scenario: Sign out returns to the sign-in page
    When I sign in to the practice site as "standard_user" with password "secret_sauce"
    And I sign out of the practice site
    Then the practice site sign-in form is shown
