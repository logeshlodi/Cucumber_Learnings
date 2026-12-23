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

  Scenario: Combine int, double, word and several strings in one scenario
    Given I own 1 laptop
    And I own 2 laptops
    And my CGPA is 7.5
    And my favourite language is Java
    Then "Arya" is elder to "Agni" and "Riya"
    And I own 3 laptops in total

  Scenario Outline: Match singular and plural with optional text and alternatives
    Given I own <count> <noun>
    Then the shelf <verb> <count> <devices>

    Examples:
      | count | noun    | verb | devices |
      | 1     | laptop  | has  | device  |
      | 4     | laptops | have | devices |
