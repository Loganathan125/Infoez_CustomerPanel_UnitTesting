Feature: to verify the profile page functionality

  @explore
  Scenario: to evrify the explore business
    Given the user tap on explore business
    When the user shold be verify the explore business page
    And the user tap on saved places in the customer panel
    And thr user should be verify the saved places page
    And the user tap on notification in the customer panel
    And the user should be verify the notification page
    And the user tap on My reviews in the customer panel
    Then the user should be verify the My reviews page
