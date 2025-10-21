package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import Pages.LoginPage;
import Hooks.Hooks; // Import the Hooks class
import org.openqa.selenium.WebDriver;


public class LoginSteps {
    private LoginPage loginPage; 
    public LoginSteps() {
       
    }
    @Given("User is in home page")
    public void user_is_in_home_page() {
      
        if (this.loginPage == null) {
            // Access the static driver directly when we know it is ready
            WebDriver activeDriver = Hooks.driver; 
            this.loginPage = new LoginPage(activeDriver); 
        }
        loginPage.waitUntilPageLoaded(); 
        System.out.println("Browser is on the homepage and ready.");
    }  
    
    @When("User clicks the 'Signup or Login' link")
    public void user_clicks_the_signup_login_link() {
        loginPage.clickSignupLogin();
    }
    
    @And("User enters email as {string}")
    public void user_enters_email_as(String email) {
        // Renamed 'enterUsername' to 'enterEmail' for clarity, assuming you updated the Pages file
        loginPage.enterEmail(email); 
    }

    @And("User enters password as {string}")
    public void user_enters_password_as(String password) {
        loginPage.enterPassword(password);
    }

    @And("User clicks the login button")
    public void user_clicks_the_login_button() {
        loginPage.clickLogin();
    }


    @Then("User is successfully logged in and sees the username {string}")
    public void user_is_successfully_logged_in_and_sees_the_username(String expectedUsername) 
    {
    	loginPage.isUserLoggedIn();
     
    }
    
    @Then("User is unable to login and sees error message as {string}")
    public void user_is_unable_to_login_and_sees_error_message_as(String expectedErrorMessage) {
        // 1. Get the actual error message text from the Page Object
        String actualErrorMessage = loginPage.getErrorMessageText();
        
        // 2. Assert that the actual message matches the expected message from the Gherkin file
        Assert.assertEquals(
            actualErrorMessage, 
            expectedErrorMessage, 
            "The invalid login error message did not match the expected text."
        );
        System.out.println("✅ Assertion Successful: Error message text matches: " + actualErrorMessage);
    }
       
    }

