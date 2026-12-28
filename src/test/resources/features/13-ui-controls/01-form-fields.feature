@ui @external
Feature: Lesson 13, part 1: every kind of form field
  Selenium's hosted web form (https://www.selenium.dev/selenium/web/web-form.html)
  has one of each common field: text, password, text area, disabled and
  read-only inputs, a select, a datalist, checkboxes, radio buttons, a colour
  picker, a date picker and a range slider. The steps say what the user does;
  ControlsSteps shows how Selenium does each one. Live only: -Pui and the
  "Live UI lessons" workflow run it.

  Background:
    Given the Selenium web form is open

  Scenario: Fill every kind of field, then send the form
    When I fill in the web form:
      | field     | value            |
      | text      | Cucumber learner |
      | password  | practice-only    |
      | text area | Less sugar       |
      | select    | Two              |
      | datalist  | Seattle          |
      | colour    | #ff0000          |
      | date      | 12/24/2026       |
    And I move the range slider 3 steps to the right
    And I tick the default checkbox and choose the default radio button
    Then the web form holds:
      | field     | value            |
      | text      | Cucumber learner |
      | text area | Less sugar       |
      | select    | 2                |
      | datalist  | Seattle          |
      | colour    | #ff0000          |
      | date      | 12/24/2026       |
      | range     | 8                |
    And both checkboxes are ticked and the default radio button is chosen
    When I send the web form
    Then the page confirms "Form submitted" with "Received!"

  Scenario: A disabled field and a read-only field cannot be changed
    Then the disabled input cannot be used
    And the read-only input keeps "Readonly input" after I type into it
