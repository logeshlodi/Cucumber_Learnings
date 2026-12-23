@tags
Feature: Tag expressions and scenario status
  Tag expressions choose what runs, on the command line with
  -Dcucumber.filter.tags and on hooks. They use and, or, not and brackets.
  The checks below use Cucumber's own tag expression parser, so they behave
  exactly as a real filter would.

  Scenario Outline: Evaluate a tag expression
    Given a scenario tagged "<tags>"
    When the run is filtered with "<expression>"
    Then the scenario is <result>

    Examples:
      | tags                 | expression                      | result   |
      | @smoke               | @smoke                          | selected |
      | @smoke @ui           | @smoke and not @ui              | skipped  |
      | @regression          | @smoke or @regression           | selected |
      | @api @slow           | @api and not (@slow or @wip)    | skipped  |
      | @api                 | @api and not (@slow or @wip)    | selected |
      | @payments @iso8583   | @payments and (@iso8583 or @iso20022) | selected |

  Scenario: Report an invalid tag expression clearly
    When the run is filtered with "@smoke and"
    Then the tag expression is rejected

  # Excluded by the default filter (not @wip). Run it on its own with
  #   ./mvnw test "-Dcucumber.filter.tags=@wip"
  # and Cucumber reports the step as PENDING, which fails the run: an
  # unfinished scenario should never pass silently.
  @wip
  Scenario: A scenario that is still being written
    Given a step that is not automated yet
