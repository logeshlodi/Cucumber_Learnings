@hooks @hook-order
Feature: Hook kinds, tag expressions and order
  Before hooks run from the lowest order value to the highest. After hooks
  run in the reverse order. A tag expression on a hook limits it to the
  scenarios that match. BeforeAll and AfterAll run once for the whole run,
  and BeforeStep and AfterStep run around every step.

  @first
  Scenario: The first scenario gets the hooks tagged for it
    Given a step that does nothing
    When another step that does nothing
    Then the before hooks ran in this order:
      | open the test data store |
      | sign in the test user    |
      | only for @first          |
    And the BeforeAll hook ran once for the whole run
    And the step hooks have run 5 times before and 4 times after this step

  @second
  Scenario: The second scenario skips the hook tagged for @first
    Given a step that does nothing
    Then the before hooks ran in this order:
      | open the test data store |
      | sign in the test user    |
      | for @second or @third    |

  @third @slow
  Scenario: A hook can use a full tag expression
    Then the before hooks ran in this order:
      | open the test data store |
      | sign in the test user    |
      | for @second or @third    |
      | for @third and not @wip  |
