Feature: Login Functionality

Background:
Given User navigate to any page
And validate the company logo
Then user clciked on login button


  
  Scenario: Validate login page
    Given Navigate to Login Page
    When User is on login page
    And user clciked on login button
    Then User is on login pop up

   @Build
  Scenario: Forgot password page
    Given User is on login pop up
    When User click on forgot password link
    Then User should Navigate to forgot password page

    @SanityTest
  Scenario Outline: Validate home page
    Given User is on login pop up
    When when user enter email "<emailid>" and password "<password>"
    And user clciked on login button
    Then User landed on home page
    
  Examples: 
    |emailid              | password |
    | syedcs36@gmail.com  |syedassam |
    | syedcs106@gmail.com |Test@123 |
    
    
    @SanityTest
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
   
    
    
    
