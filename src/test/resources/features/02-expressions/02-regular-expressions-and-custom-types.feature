@expressions @regex
Feature: Regular expressions, multi-group parameter types and anonymous parameters
  Cucumber Expressions cover most steps. A regular expression (anchored with
  ^ and $) is still useful for legacy glue or unusual formats. A parameter
  type can turn several capture groups into one object, and the anonymous {}
  parameter hands the text to a default transformer.

  Scenario: Match a step with a classic regular expression
    Given the course "BDD with Cucumber" costs 499 rupees
    Then the course price is 499 rupees

  Scenario: Turn two capture groups into one Money value
    Given a voucher worth 12.50 USD
    Then the voucher is worth 12.50 in USD

  Scenario Outline: Let the default transformer convert an anonymous parameter
    Given the lesson difficulty is <difficulty>
    Then the difficulty rank is <rank>

    Examples:
      | difficulty   | rank |
      | BEGINNER     | 1    |
      | INTERMEDIATE | 2    |
      | ADVANCED     | 3    |
