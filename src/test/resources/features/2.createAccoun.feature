@create
Feature: To verify the create account infoez mobile application

  Scenario Outline: to verify the create customer account
    Given the user click on sign in button
    When the user click on create account button
    And the user click on customer button
    And the user enter name "<name>"
    And the user enter email "<email>"
    And the user Enter password "<password>"
    And the user click on register button
    Then the user should be verify the registerAccount

    Examples:
      | name | email          | password |
      | Yal  | yal@infoez.com | Yal@123  |

  Scenario Outline: to verify the create Business Owner Account
    Given the user click on  sign in btn
    When the user click on create account btn
    And the user click on Busines btn
    And the user enter UserName "<username>"
    And the user enter Emailaddress "<emailAddress>"
    And the user Enter PasswordAddress "<passwordAddress>"
    And the user click on register btn
    Then the user should be verify the Business register Account

    Examples:
      | username | emailAddress     | passwordAddress |
      | Vijay    | vijay@infoez.com | Vijat@123       |
