package Pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        // Using a standard 10-second wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
    }

//=============================================================================================================================//
    // Page Elements
//=============================================================================================================================// 
    
   
    @FindBy(xpath = "//a[normalize-space(text())='Signup / Login']")
    WebElement signuplink;
    
    @FindBy(xpath = "//input[@name='email']") 
    WebElement emailfld;

    @FindBy(xpath = "//input[@name='password']") 
    WebElement passwordField;
  
    @FindBy(xpath = "//button[@type='submit' and text()='Login']")
    WebElement loginButton;
    
    @FindBy(xpath= "//a[contains(normalize-space(.),'Testsurya')]")
    By userloginLink;		
    
    @FindBy(xpath ="//*[contains(text(), 'Your email or password is incorrect!')]")		
    WebElement invalidmsg;
    
//=============================================================================================================================//
   // Methods (Actions and Verifications)
//=============================================================================================================================//

    public void waitUntilPageLoaded() {
        wait.until(ExpectedConditions.visibilityOf(signuplink));
        wait.until(ExpectedConditions.elementToBeClickable(signuplink));
    }
    
    public void clickSignupLogin() {
        signuplink.click();
    }
    
    
    public void enterEmail(String email) {
        // Wait for the field to be visible after clicking the link
        wait.until(ExpectedConditions.visibilityOf(emailfld)); 
        emailfld.clear();
        emailfld.sendKeys(email);
    }

  
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    
    public void clickLogin() {
    	loginButton.click();
    }
    
   
    public void isUserLoggedIn() {
    	try {
    	    wait.until(ExpectedConditions.visibilityOfElementLocated(userloginLink));
    	    System.out.println("✅ Success: Username element is visible, login confirmed.");
    	} catch (Exception e) {
    	    System.out.println("❌ Failure: Username element did not become visible within the timeout.");
    	}
		
    }
    

    public String getErrorMessageText() {
        String errorMessage = "";
        try {
            // 1. Wait until the element is visible using the WebElement reference
            WebElement errorElement = wait.until(ExpectedConditions.visibilityOf(invalidmsg));
            
            // 2. Get the text from the element
            errorMessage = errorElement.getText();
            
            System.out.println("⚠️ Found Error Message: " + errorMessage);
            
        } catch (Exception e) {
            System.out.println("❌ Failure: Invalid login message element did not become visible within the timeout.");
            // Return an empty string or throw an assertion error in the step definition
        }
        
        // 3. Return the retrieved error message text
        return errorMessage;
    }
    
 
       }