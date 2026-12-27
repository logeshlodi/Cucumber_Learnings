@basics
Feature: Background and step keywords
  A Background runs before every scenario in its feature, so shared
  preconditions are written once. And, But and * continue the previous
  step type and only change how the scenario reads.

  Background: The student has finished school
    Given the student finished high school
    And the student finished higher secondary

  Scenario: Join a medical course
    Given the student applied for the "Medicine" course
    When the student clears the entrance exam
    Then the student is eligible for the "Medicine" course

  Scenario: Join an engineering course
    Given the student applied for the "Engineering" course
    When the student clears the entrance exam
    Then the student is eligible for the "Engineering" course
    But the student is not eligible for the "Medicine" course

  Scenario: Use the asterisk keyword for a list of facts
    * the student applied for the "Law" course
    * the student clears the entrance exam
    * the student is eligible for the "Law" course
