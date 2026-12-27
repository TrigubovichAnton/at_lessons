Feature: SwagLabs site
  Background:
    Given open page "https://www.saucedemo.com/"

  Scenario Outline: "Check login in SwagLabs"
    When input login "<Login>"
    And input password "<Password>"
    And press button
    Then product page is opened
    Examples:
    |Login|Password|
    |standard_user   |    secret_sauce    |
    |problem_user  |     secret_sauce   |
    |performance_glitch_user           |          secret_sauce          |
    |error_user                 |          secret_sauce          |

@Negative
Scenario: "Negative login in SwagLabs"
  When input login "locked_out_user"
  And input password "secret_sauce"
  And press button
  But we found error "Epic sadface: Sorry, this user has been locked out."


