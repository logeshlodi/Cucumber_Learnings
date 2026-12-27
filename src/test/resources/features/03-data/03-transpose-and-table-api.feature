@data @tables
Feature: Transposed tables, default transformers, the DataTable API and table diffs
  A vertical table reads well for one object; @Transpose flips it. Rows map
  to records through the default entry transformer. The DataTable API gives
  full control, and DataTable.diff shows every difference at once.

  Scenario: Read a vertical table as one object with @Transpose
    Given this lesson card:
      | title   | Data tables |
      | level   | BEGINNER    |
      | minutes | 20          |
    Then the lesson card is "Data tables" at BEGINNER level for 20 minutes

  Scenario: Map rows to records with the default entry transformer
    Given these lesson cards:
      | title         | level    | minutes |
      | Hooks         | BEGINNER | 15      |
      | Parallel runs | ADVANCED | 30      |
    Then the total study time is 45 minutes
    And the lesson titles are:
      | Hooks         |
      | Parallel runs |

  Scenario: Convert single cells to an enum list
    Given the levels on offer are:
      | BEGINNER     |
      | INTERMEDIATE |
    Then 2 levels are on offer and the highest rank is 2

  Scenario: Work with the DataTable API directly
    Given the raw timetable:
      | day     | topic       |
      | Monday  | Gherkin     |
      | Tuesday | Expressions |
    Then the timetable has 2 lessons and "Tuesday" teaches "Expressions"
