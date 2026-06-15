Feature: Registartion Functionality

Background:
Given User navigate to any page
And validate the company logo


  @Build 
  Scenario: Validate login page
    Given Navigate to Login Page
    When User is on login page
    And user clciked on login button
    Then User is on login pop up


    
   @SanityTest @RegressionTest @SmokeTest @Registartionfeature 
   Scenario: Validate registartion page
   Given User is on login pop up
   And user clicks on registartion link 
   And user navigate to registration page
   When user enter detail 
   |Syed Hoque|
   |syed123@gmail.com|
   |Test@123|
   |9876545673|
   Then click on i am expiericed 
   Then Register now button displayed 
   
    
    
    
