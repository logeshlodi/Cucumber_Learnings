@ui @local
Feature: Lesson 11, part 1: generic, reusable UI steps
  The same few steps drive any page: open, type into a field, click a button,
  check what an element shows. Every name in quotes is the element's data-test
  attribute (see GenericUiSteps). No new Java is needed for a new scenario.

  Read the scenarios below as a product owner would. They are correct, but
  they describe clicks, not the rule. Part 2 says the same thing in business
  language; compare the two before you choose a style for a team.

  Scenario: A standard shopper signs in and sees the products
    Given I open the practice site
    When I type "standard_user" into the "username" field
    And I type "secret_sauce" into the "password" field
    And I click the "login-button" button
    Then the "title" element shows "Products"
    And I see 6 "inventory-item" elements

  Scenario: A locked-out shopper cannot sign in
    Given I open the practice site
    When I type "locked_out_user" into the "username" field
    And I type "secret_sauce" into the "password" field
    And I click the "login-button" button
    Then the "error" element shows "Epic sadface: Sorry, this user has been locked out."
