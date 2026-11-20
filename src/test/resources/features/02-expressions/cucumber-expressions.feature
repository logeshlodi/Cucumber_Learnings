@expressions
Feature: Cucumber Expressions and parameter types
  Cucumber Expressions make step definitions typed and readable.

  Scenario: Use built-in numeric parameter types
    Given I have 3 practice exercises
    When I complete 1 practice exercise
    Then I have 2 practice exercises left

  Scenario: Convert a custom learner parameter type
    Given learner Ada starts the "Cucumber Expressions" module
    Then the learner name is "Ada"
    And the current module is "Cucumber Expressions"
