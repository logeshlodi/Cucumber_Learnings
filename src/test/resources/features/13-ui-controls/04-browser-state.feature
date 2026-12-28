@ui @external
Feature: Lesson 13, part 4: cookies, local storage and screenshots
  What the browser keeps between pages, and a picture of the page for the
  report. Selenium's web form is only the page these run on. Live only.

  Background:
    Given the Selenium web form is open

  Scenario: Add, read and delete a cookie
    When I add the cookie "theme" with the value "dark"
    Then the browser has the cookie "theme" with the value "dark"
    When I delete the cookie "theme"
    Then the browser has no cookie "theme"

  Scenario: Keep a value in local storage across a reload
    When I store "dark" under "theme" in local storage
    And I reload the page
    Then local storage still holds "dark" under "theme"

  Scenario: Attach a screenshot of the page and of one field to the report
    When I attach a screenshot of the page and of the text field
    Then the report has 2 screenshots for this scenario
