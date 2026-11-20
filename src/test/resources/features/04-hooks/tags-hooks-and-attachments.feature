@learning @hooks
Feature: Tags, hooks, and report attachments
  Named conditional hooks keep setup and teardown close to the behaviour they support.

  Background:
    Given a fresh learning session

  @fast
  Scenario: Attach a useful learning-session summary
    When I open the "Hooks and tags" lesson
    Then the opened lesson is "Hooks and tags"
