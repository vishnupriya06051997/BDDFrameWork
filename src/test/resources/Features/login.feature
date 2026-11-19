Feature: login validation
  Background:
    Given In my login page
#  WITHOUT PARAMETERIZATION
#  Scenario: login with valid username and valid password
#    Given In my login page
##    precondition
#    When I enter valid username and password
##    action
#    Then I should be logged in successfully
##    expected result

#  WITH PARAMETERIZATION
#  Scenario: login with valid username and valid password
#    Given In my login page
#    When I enter valid username "standard_user" and password "secret_sauce"
#    Then I should be logged in successfully

    Scenario Outline: Login with multiple credentials
      When I enter valid username <username> and password <password>
      Then I should be logged in successfully or unsuccessfully

      Examples:
        | username      | password     |
        | vishnu        | 1234         |
        | priya         | 5678         |
        | standard_user | secret_sauce |












