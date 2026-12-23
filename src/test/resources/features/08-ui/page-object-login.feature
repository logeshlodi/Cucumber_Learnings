@ui @local
Feature: Page Object UI lesson on a local practice site
  The practice page is served from the test classpath by the JDK's file
  server, so this lesson needs a browser but no public website. Steps talk to
  Page Objects, never to locators. A failed scenario attaches a screenshot.

  Background:
    Given the practice site sign-in page is open

  Scenario: Sign in and see the course table
    When I sign in to the practice site as "Admin" with password "admin123"
    Then the dashboard welcomes "Admin"
    And the dashboard lists these courses:
      | Gherkin basics  | Beginner     |
      | Hooks and order | Intermediate |
      | Parallel runs   | Advanced     |

  Scenario Outline: Show a clear error for a failed sign-in
    When I try to sign in to the practice site as "<username>" with password "<password>"
    Then the practice site shows the error "<error>"

    Examples:
      | username | password | error                              |
      | Admin    | wrong    | Invalid credentials                |
      |          | admin123 | Username and password are required |

  Scenario: Sign out returns to the sign-in page
    When I sign in to the practice site as "Admin" with password "admin123"
    And I sign out of the practice site
    Then the practice site sign-in form is shown
