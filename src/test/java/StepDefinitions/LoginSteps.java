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
    
    // 1. REMOVE the local 'private WebDriver driver = Hooks.driver;'
    //    We will access the driver directly via Hooks.driver inside the methods.
    
    private LoginPage loginPage; 

    
    public LoginSteps() {
       
    }
    
    // --- GIVEN STEP ---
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

    // --- THEN STEP ---
 // StepDefinitions.LoginSteps.java

    @Then("User is successfully logged in and sees the username {string}")
    public void user_is_successfully_logged_in_and_sees_the_username(String expectedUsername) {
        
        // 1. The assertion accepts the boolean result of isUserLoggedIn()
        Assert.assertTrue(
            loginPage.isUserLoggedIn(), // <-- Consumes the TRUE/FALSE value
            "Login failed: Expected user profile link was not displayed."
        );
        
        // 2. The second step verifies the text content, which is a separate check.
        String actualLoggedInText = loginPage.getLoggedInText();
        Assert.assertTrue(
            actualLoggedInText.contains(expectedUsername),
            "Username mismatch..."
        );
    }
}