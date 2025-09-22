#Author
#Date
#Description


@SmokeTest
Feature: Login functionality
  Scenario Outline: Login test    
    Given User is on login page
    When User enters valid "<uname>" and "<pass>"
    And Click on login button
    Then User should be redirected to the homepage
    
    Examples:
    | uname   | pass        |
    | student | Password123 |
    
    
    

