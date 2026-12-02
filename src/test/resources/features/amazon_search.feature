@smoke
Feature: Amazon Search Feature

  Background:
    Given the user opens Amazon

  Scenario: Search a product
    When the user searches for "iphone 15"
    Then search results are displayed

  Scenario Outline: Search for many product
    When the user searches for "<product>"
    Then search results are displayed
    Examples:
      | product |
      | iphone 15  |
      | laptop     |
      | headphones |
