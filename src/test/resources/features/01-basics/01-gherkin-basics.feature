@learning
Feature: Gherkin basics
  BDD scenarios describe observable behaviour in a shared language.

  Background:
    Given a fresh learning session

  @fast
  Scenario: Open a first lesson
    When I open the "Gherkin basics" lesson
    Then the learning session is active
    And the opened lesson is "Gherkin basics"
