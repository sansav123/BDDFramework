Feature: Velocity Ecom Login

#  Scenario: Velocity login using Admin
#    Given  user is on login page
#    When user click on Admin button
#    And user enter userid "9923478751"
#    And user enter password "Velocity@123"
#    And user click on Access Dashboard
#    Then user navigate to Dashboard page
#
#  Scenario: Velocity login using Admin
#    Given user is on login page
#    When user click on Admin button
#    And user enter userid "8888888888"
#    And user enter password "Test@123"
#    And user click on Access Dashboard
#    Then user navigate to Dashboard page
#    Then user can access the product list

  Scenario Outline: Velocity login using Admin
    Given user is on login page
    When user click on Admin button
    And user enter userid "<username>"
    And user enter password "<password>"
    And user click on Access Dashboard
    Then user navigate to Dashboard page
    Then user can access the product list

    Examples:
      | username   | password   |
      | 7777777777 | admin@123  |
      | 9999999999 | admin@1234 |
      | 8888888888 | admin@876  |

