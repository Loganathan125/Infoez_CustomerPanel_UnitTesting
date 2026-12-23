 @home
Feature: to verify the home page  location and explore category

  Scenario: to verify the location field in the home page
    Given the user tap on location field
    When the user choosyour city popup should be displayed
    And the user select city "Chennai" from  list
    Then the Home page should be display location "Chennai"
    And the admin tap on lodation field
    And the amin tap on use my current location
    And the admin tap on this time option
    And the admin tap near me option
    Then the Nearby business should be displayed

  Scenario Outline: to verify search with valid and  invalid values
    Given the admin enter a value "<searchfield>"
    When the admin tap search bar

    Examples:
      | searchfield   | result |
      | Test Business | Valid  |

  Scenario: to verify the explore categories
    When the users select Gym&Fitness category
    And the Explore businesses page should be displayed
    And the admin tap see all
    Then the admin tap view all
    When the admin tap on control center card
    Then the admin validate the control center page

 
  Scenario: to verify the local business
    When the user tap on local business
    Then the user should be verify the profile page
