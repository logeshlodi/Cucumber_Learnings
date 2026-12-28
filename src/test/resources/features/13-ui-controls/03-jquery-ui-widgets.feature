@ui @external
Feature: Lesson 13, part 3: widgets that are not native controls
  jQuery UI's demo pages (https://jqueryui.com/resources/demos/) build
  controls from divs and lists: a calendar, an autocomplete list, a custom
  select menu, a menu with submenus, tooltips, a modal dialog and drag and drop.
  Selenium's Select class and plain sendKeys are not enough for them. Live only.

  Scenario: Pick a day in a date picker
    Given the jQuery UI demo "datepicker/default.html" is open
    When I open the date picker and pick day 15
    Then the date field shows a date on the 15th

  Scenario: Pick from an autocomplete list
    Given the jQuery UI demo "autocomplete/default.html" is open
    When I type "ja" and pick "Java" from the suggestions
    Then the field holds "Java"

  Scenario: Pick from a custom select menu
    Given the jQuery UI demo "selectmenu/default.html" is open
    When I open the speed menu and pick "Fast"
    Then the speed menu shows "Fast"

  Scenario: Hover to open a submenu
    Given the jQuery UI demo "menu/default.html" is open
    When I hover over the menu item "Music"
    Then the menu item "Rock" is shown

  Scenario: Read a tooltip
    Given the jQuery UI demo "tooltip/default.html" is open
    When I hover over the age field
    Then a tooltip says "We ask for your age only for statistical purposes."

  Scenario: Close a modal dialog
    Given the jQuery UI demo "dialog/modal-confirmation.html" is open
    Then a modal dialog titled "Empty the recycle bin?" is shown
    When I press "Cancel" in the dialog
    Then the dialog is closed

  Scenario: Drag a box onto a target
    Given the jQuery UI demo "droppable/default.html" is open
    When I drag the small box onto the target
    Then the target says "Dropped!"
