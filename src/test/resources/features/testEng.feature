Feature: Website title verification

  Scenario: Open the home page
    Given the user opens the website "https://example.com"
    Then the page title is "Example Domain"