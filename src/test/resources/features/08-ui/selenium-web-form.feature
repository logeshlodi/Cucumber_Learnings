@ui @external
Feature: Selenium sample web form on its live page
  Selenium's own hosted test page (https://www.selenium.dev/selenium/web/web-form.html).
  It needs the internet, so the default verify leaves it out; -Pui and the
  "Live UI lessons" workflow run it on the live page.

  Scenario: Submit the Selenium sample web form
    Given the Selenium sample web form
    When I submit the web form with "Cucumber learner"
    Then the web form confirms receipt
