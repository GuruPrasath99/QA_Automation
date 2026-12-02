@smoke
Feature: Amazon Search Feature

  Scenario: Search a product
    Given the user opens Amazon
    When the user searches for "iphone 15"
    Then search results are displayed