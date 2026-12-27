@data
Feature: Scenario Outlines and Data Tables
  Examples cover variations, while DataTableType maps tables to domain objects.

  Scenario: Map a course catalogue to Java records
    Given the learning catalogue contains:
      | title                | level        | hours |
      | Gherkin fundamentals | beginner     | 2     |
      | Cucumber Expressions | intermediate | 3     |
    Then the catalogue has 2 courses
    And the catalogue includes "Cucumber Expressions" at "intermediate" level

  Scenario Outline: Calculate learning progress
    Given a learner has completed <completed> of <total> lessons
    Then the learning progress is <progress>%

    Examples:
      | completed | total | progress |
      | 1         | 4     | 25       |
      | 3         | 4     | 75       |
