@ui @local
Feature: Lesson 11, part 2: the same behaviour in business language
  These scenarios check exactly what part 1 checks, but each step says what
  the shopper wants, not which field they click. The steps call Page Objects
  (ShopperSteps, then LoginPage and DashboardPage), so a redesigned sign-in
  form is fixed in one class and no feature file changes.

  When to use which:
  - Business steps (this file) for scenarios people read: acceptance criteria,
    living documentation, anything a product owner signs off.
  - Generic steps (part 1) for quick checks by testers, or a smoke test of a
    page nobody has modelled yet. Keep them out of the documentation.
  - Do not mix the two styles in one scenario: the reader loses the thread.

  Rule: Only shoppers whose account is open can sign in

    Scenario: A standard shopper signs in and sees the products
      Given a standard shopper is signed in
      Then they see the product list with 6 products

    Scenario: A locked-out shopper cannot sign in
      When a locked-out shopper tries to sign in
      Then they are told their account is locked
