@ui @external
Feature: Lesson 13, part 2: the classic controls on the-internet
  the-internet.herokuapp.com (kept by Sauce Labs for Elemental Selenium) has
  one small page per tricky control. Each scenario opens one of them. The logins
  used here are the ones those pages print for learners. Live only.

  Scenario: Tick and untick checkboxes
    Given the-internet's "checkboxes" page is open
    When I tick checkbox 1 and untick checkbox 2
    Then checkbox 1 is ticked and checkbox 2 is not

  Scenario: Pick from a native drop-down
    Given the-internet's "dropdown" page is open
    When I choose "Option 2" from the drop-down
    Then the drop-down shows "Option 2"

  Scenario Outline: Answer a JavaScript <dialog>
    Given the-internet's "javascript_alerts" page is open
    When I press "<button>" and <answer> the dialog
    Then the result says "<result>"

    Examples:
      | dialog  | button               | answer             | result                            |
      | alert   | Click for JS Alert   | accept             | You successfully clicked an alert |
      | confirm | Click for JS Confirm | dismiss            | You clicked: Cancel               |
      | prompt  | Click for JS Prompt  | type "Hi" into     | You entered: Hi                   |

  Scenario: A right-click opens the page's own context menu alert
    Given the-internet's "context_menu" page is open
    When I right-click the hot spot
    Then an alert says "You selected a context menu"

  Scenario Outline: Press the <key> key
    Given the-internet's "key_presses" page is open
    When I press the "<key>" key in the field
    Then the result says "You entered: <shown>"

    Examples:
      | key    | shown  |
      | Escape | ESCAPE |
      | Space  | SPACE  |
      | a      | A      |

  Scenario: Hover over a picture to see its caption
    Given the-internet's "hovers" page is open
    When I hover over picture 2
    Then its caption says "name: user2"

  Scenario: Read a frame inside a frame
    Given the-internet's "nested_frames" page is open
    Then the middle frame says "MIDDLE" and the bottom frame says "BOTTOM"

  Scenario: Work in a new window, then come back
    Given the-internet's "windows" page is open
    When I open "Click Here" in its new window
    Then the new window's heading is "New Window"
    And after closing it I am back on "Opening a new window"

  Scenario: Look inside shadow DOM
    Given the-internet's "shadowdom" page is open
    Then the first custom paragraph has a shadow root with a slot named "my-text"

  Scenario: Move a slider with the keyboard
    Given the-internet's "horizontal_slider" page is open
    When I press the right arrow 4 times on the slider
    Then the slider shows "2"

  Scenario: Wait for content that loads late
    Given the-internet's "dynamic_loading/2" page is open
    When I press "Start"
    Then "Hello World!" appears within 15 seconds

  Scenario: Wait for controls that go away and come back
    Given the-internet's "dynamic_controls" page is open
    When I press "Remove"
    Then the message says "It's gone!" and the checkbox is gone
    When I press "Enable"
    Then I can type "typed after the wait" into the text field

  Scenario: Add elements, then remove one
    Given the-internet's "add_remove_elements/" page is open
    When I add 3 elements and delete 1
    Then 2 "Delete" buttons are left

  Scenario: Find the broken images
    Given the-internet's "broken_images" page is open
    Then 2 of the 3 images are broken

  Scenario Outline: A link that answers <status>
    Then the-internet's "<path>" answers <status> without following redirects

    Examples:
      | path             | status |
      | status_codes/200 | 200    |
      | status_codes/404 | 404    |
      | status_codes/500 | 500    |
      | redirect         | 302    |

  Scenario: Sort a table by a column
    Given the-internet's "tables" page is open
    When I sort the second table by "Last Name"
    Then its last names are in alphabetical order

  Scenario: Scroll an endless page
    Given the-internet's "infinite_scroll" page is open
    When I scroll to the end of the page until more paragraphs load
    Then there are more paragraphs than at the start

  Scenario: Close a modal that opens by itself
    Given the-internet's "entry_ad" page is open
    Then a modal titled "This is a modal window" opens by itself
    When I close the modal
    Then the modal is gone

  Scenario: Get past the browser's login popup (HTTP Basic auth)
    When I open the-internet's "basic_auth" as "admin" with password "admin"
    Then the page says "Congratulations! You must have the proper credentials."

  Scenario: Log in with a form, then log out
    Given the-internet's "login" page is open
    When I log in as "tomsmith" with password "SuperSecretPassword!"
    Then the flash message says "You logged into a secure area!"
    When I press "Logout"
    Then the flash message says "You logged out of the secure area!"

  Scenario: Upload a file
    Given the-internet's "upload" page is open
    When I upload a file named "cucumber-practice.txt"
    Then the page lists "cucumber-practice.txt" as uploaded

  Scenario: Tell the page where I am
    Given the-internet's "geolocation" page is open
    And the browser reports the location 51.5, -0.12
    When I press "Where am I?"
    Then the page shows latitude "51.5" and longitude "-0.12"
