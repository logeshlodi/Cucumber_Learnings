@state
Feature: Scenario-scoped state with dependency injection
  PicoContainer shares a fresh world between step-definition classes in one scenario.

  Scenario: Track one learner's completed lesson
    Given "Asha" starts a learning plan
    When the learner completes "Scenario-scoped state"
    Then "Asha" has completed 1 lesson
