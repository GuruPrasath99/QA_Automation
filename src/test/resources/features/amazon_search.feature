Feature: Amazon Search Feature

  Background:
    Given the user opens Amazon

  @smoke
  Scenario: Search a product
    When the user searches for "iphone 15"
    Then search results are displayed

    @regression
  Scenario Outline: Search for many product
    When the user searches for "<product>"
    Then search results are displayed
    Examples:
      | product |
      | iphone 15  |
      | laptop     |
      | headphones |

      @regression
  Scenario: Show login data
    When the user enters these login details
      | username | password |
      | guru     | pass123  |
      | tester   | secret1  |