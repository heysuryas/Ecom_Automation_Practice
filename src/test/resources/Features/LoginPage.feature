@Login
Feature: User Account Login Functionality

  # This Scenario Outline runs the scenario for every row in the Examples table, 
  # allowing you to test multiple users without duplicating the steps.
  Scenario Outline: Successful user login and profile verification
    
    # Matches: @Given("User is in home page")
    Given User is in home page
    
    # Matches: @When("User clicks the 'Signup/Login' link")
    When User clicks the 'Signup or Login' link
    
    # Matches: @And("User enters email as {string}")
    And User enters email as '<Email>'
    
    # Matches: @And("User enters password as {string}")
    And User enters password as '<Password>'
    
    # Matches: @And("User clicks the login button")
    And User clicks the login button
    
    # Matches: @Then("User is successfully logged in and sees the username {string}")
    Then User is successfully logged in and sees the username '<ExpectedUsername>'
		
Examples:
      | Email                   | Password          | ExpectedUsername        |
      | testsurya111@gmail.com  | testsurya111      | Testsurya testsurya111  |
    	
      		

  Scenario Outline: unsucessful user login and profile verification
    
    # Matches: @Given("User is in home page")
    Given User is in home page
    
    # Matches: @When("User clicks the 'Signup/Login' link")
    When User clicks the 'Signup or Login' link
    
    # Matches: @And("User enters email as {string}")
    And User enters email as '<Email>'
    
    # Matches: @And("User enters password as {string}")
    And User enters password as '<Password>'
    
    # Matches: @And("User clicks the login button")
    And User clicks the login button
    
    # Matches: @Then("User unable to login and view msg")
    Then User is unable to login and sees error message as '<ExpectedErrorMessage>'
		
Examples:
      | Email                   | Password          | ExpectedUsername        |ExpectedErrorMessage                  |
      | validuser2@example.com  | password123       | User2                   |Your email or password is incorrect!  |	
      
      
      