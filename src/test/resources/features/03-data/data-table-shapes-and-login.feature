@data @login
Feature: Data table shapes and a data-driven login
  The same table can reach Java in different shapes. Pick the shape that
  matches the table: a list of rows when there is no header, a list of maps
  when the first row names the columns, and a single map for key/value pairs.
  The login runs against an in-memory demo service, so it needs no website.

  Scenario: Read a table without a header as a list of rows
    Given the demo login page is open
    When I sign in with these credentials:
      | Admin | admin123 |
    Then I see the dashboard

  Scenario: Read a table with a header as a list of maps
    Given the demo login page is open
    When I sign in with these named credentials:
      | username | password |
      | Admin    | admin123 |
    Then I see the dashboard

  Scenario: Read a two-column table as key/value pairs
    Given the demo login page is open
    When I sign in with this form:
      | username | Admin    |
      | password | admin123 |
    Then I see the dashboard

  @negative
  Scenario: Reject a single-column list of values that is too short
    Given the demo login page is open
    When I try to sign in with only these values:
      | Admin |
    Then I see the error "Username and password are required"

  Scenario Outline: Sign in with valid and invalid credentials
    Given the demo login page is open
    When I sign in as "<username>" with password "<password>"
    Then the login result is "<result>"

    @positive
    Examples: Accepted credentials
      | username | password | result    |
      | Admin    | admin123 | dashboard |

    @negative
    Examples: Rejected credentials
      | username | password | result              |
      | Admin    | admin13  | Invalid credentials |
      | admin    | admin123 | Invalid credentials |
      |          | admin123 | Username and password are required |
