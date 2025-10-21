package StepDefinitions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import Pages.LoginPage;
import Hooks.Hooks; // Import the Hooks class
import org.openqa.selenium.WebDriver;


public class Prod_Add_to_cart_steps {
    private Prod_Add_to_cart_steps prod_Addcart_steps; 
    public Prod_Add_to_cart_steps() {
       
    }

    
    
    
    @Given("User on User home page")
    public void user_is_in_Userhome_page() {
      
        if (this.prod_Addcart_steps == null) {
            // Access the static driver directly when we know it is ready
            WebDriver activeDriver = Hooks.driver; 
            this.prod_Addcart_steps = new Prod_Add_to_cart_steps(activeDriver); 
        }
        prod_Addcart_steps.waitUntilPageLoaded(); 
        System.out.println("Browser is on the homepage and ready.");
    }  
    
    @When(" User clicks on Products button")
    public void user_clicks_the_signup_login_link() {
    	
    }
    
    @And("User Hover over first product")
    public void user_enters_email_as(String email) {
        // Renamed 'enterUsername' to 'enterEmail' for clarity, assuming you updated the Pages file
    	
    }

    @And("User click Add to cart button")
    public void user_enters_password_as(String password) {
    	
    }

    @And("User click on view cart button")
    public void user_clicks_the_login_button() {
    	
    }


    @Then("User able to view both products in the cart")
    public void user_is_successfully_logged_in_and_sees_the_username(String expectedUsername) 
    {
    	
     
    }
    @Then("And User able to view prices,quantity and total price")
    public void user_is_successfully_logged_in_and_sees_the_username(String expectedUsername) 
    {
    	
     
    }
       
    }

