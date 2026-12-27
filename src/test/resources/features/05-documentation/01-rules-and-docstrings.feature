@documentation
Feature: Rules and typed Doc Strings
  Rules communicate business constraints, and Doc Strings carry structured input.

  Rule: Every lesson card has a clear title and outcome

    Scenario: Read lesson metadata from JSON
      Given the lesson metadata:
        """json
        {
          "title": "Rules and Doc Strings",
          "outcome": "Model structured learning content"
        }
        """
      Then the lesson title is "Rules and Doc Strings"
      And the lesson outcome is "Model structured learning content"

  Rule: Learners earn progress from completed lessons

    Scenario: Show a complete lesson plan
      Given a learner has completed 5 of 5 lessons
      Then the learning progress is 100%
