#This is a sample feature file writing.
Feature: This feature file to write test cases for the login page scenarios.

  @Smoke @Regression
  Scenario: This scenario is to test the login functionality with valid credential.
    Given Launch the browser and load the url
    When Provide valid username and password then hit login
    Then Validate if the user logged in successfully

  #Scenario: This scenario is to test login with invalid credential.
  #	Given Launch the browser and load the url
  #	When Provide invalid username and password then hit login
  #	Then Validate if the user is not logged in successfully
  #Scenario: This scenario is to test the iphone purchase using credit card
  #	Given Launch browser and load url
  #	And login to to the account
  #	When search iphone model and add to the cart
  #	And go to check out page and provide valid CC detail
  #	And enter valid address and place order
  #	Then validate if the order placed successfully and Order num generated
  #	And log out from the accoutnt and close browser
  Scenario Outline: This scenario is to test the login functionality with valid credential.
    Given Launch the browser and load the url
    When Provide valid "<Username>" and "<Password>" then hit login
    Then Validate if the user logged in successfully

    Examples: 
      | Username      | Password     |
      | standard_user | secret_sauce |
      | problem_user  | secret_sauce |
