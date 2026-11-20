@ui @external
Feature: Optional Selenium UI lesson
  This tagged lesson is intentionally excluded from default verification.

  Scenario: Submit the Selenium sample web form
    Given the Selenium sample web form
    When I submit the web form with "Cucumber learner"
    Then the web form confirms receipt
