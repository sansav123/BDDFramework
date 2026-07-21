Feature: Validate Velocity Ecom Dashboard page
  Scenario: Validate Dashboard as a Admin
    Given user click on Admin Button
    When user enters username "9923478751"
      And user enters password "Velocity@123"
    And user click on Access Dashboard Button
    Then user should be on Dashboard page

  Scenario: Validate Inventory Update as Admin
    Given user click on Admin Button
    When user enters username "9923478751"
    And user enters password "Velocity@123"
    And user click on Access Dashboard Button
    And dashboard page should be displayed
    And user lick on inventory update
    Then verify the card value