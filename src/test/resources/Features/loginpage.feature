Feature: Login Functionality for OpenCart E-commerce Website

  As a user of the OpenCart Website
  I want to be able to login with my account
  So that I can access my account related features and manage my orders

  Background:
    Given I am on the OpenCart login page

    Scenario: Successful login with valid credentials
      Given I have entered valid username and  password
      When I click on the login button
      Then I should be logged in successfully


  Scenario Outline: Unsuccessful login with invalid or empty credentials
    Given I have entered invalid "<username>" and "<password>"
    When I click on the login button
    Then I should see an error message indicating "<error message>"

    Examples:
      | username          | password        | error_message                                          |
      | invalid@email.com | invalidPassword | Warning:No matches for E-mail Address and/or Password. |
      | abcccc            | validPassword   | Warning:No matches for E-mail Address and/or Password. |
      | valid@email.com   | abccc           | Warning:No matches for E-mail Address and/or Password. |

  Scenario: Navigetting to the forgotten password page
  When I click on the "Forgotten Password" link
  Then I should be redirted to the password reset page
