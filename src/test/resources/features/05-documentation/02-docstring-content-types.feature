@documentation @docstrings
Feature: Doc String content types and Backgrounds inside Rules
  A Doc String with no content type arrives as plain text. A content type
  such as xml picks the matching @DocStringType converter. A Background
  inside a Rule runs only for that Rule's scenarios.

  Rule: Release notes start empty for every scenario in this rule

    Background:
      Given the release notes are empty

    Scenario: Read a plain-text Doc String
      When I add these release notes:
        """
        Restored the Background lesson.
        Added hook order checks.
        """
      Then the release notes have 2 lines

    Scenario: Pick a converter by Doc String content type
      When I add this release note:
        """xml
        <note>
          <title>Windows CI</title>
          <lines>1</lines>
        </note>
        """
      Then the latest note is "Windows CI" with 1 line

  Rule: XML from a feature file is parsed safely

    Scenario: Refuse XML that declares a DOCTYPE
      When I try to add this release note:
        """xml
        <!DOCTYPE note [ <!ENTITY secret SYSTEM "file:///etc/passwd"> ]>
        <note><title>&secret;</title><lines>1</lines></note>
        """
      Then the release note is rejected
