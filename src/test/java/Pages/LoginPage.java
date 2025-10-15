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

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        // Using a standard 10-second wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
    }

//=============================================================================================================================//
    // Page Elements
//=============================================================================================================================// 
    
    // FIX: Using standard single quotes and text() for the link
    @FindBy(xpath = "//a[normalize-space(text())='Signup / Login']")
    WebElement signuplink;
   

    // FIX: Simplified the email field locator to just the unique name attribute
    @FindBy(xpath = "//input[@name='email']") 
    WebElement emailfld;

    // Correct locator for the password field
    @FindBy(xpath = "//input[@name='password']") 
    WebElement passwordField;

    // Robust locator for the Login button inside the form
    @FindBy(xpath = "//button[@type='submit' and text()='Login']")
    WebElement loginButton;
    
    // FIX: Using standard single quotes. This points to the whole "Logged in as..." link
    @FindBy(xpath= "//a[contains(normalize-space(.), 'Logged in as')]")
    WebElement userloginLink;		
    
    // FIX: Using standard single quotes for the error message
    @FindBy(xpath ="//div[contains(text(), 'Your email or password is incorrect!')]")		
    WebElement invalidmsg;
    
    
//=============================================================================================================================//
   // Methods (Actions and Verifications)
//=============================================================================================================================//

    /**
     * Waits for the Signup/Login link to be visible and clickable (page loaded check).
     */
    public void waitUntilPageLoaded() {
        wait.until(ExpectedConditions.visibilityOf(signuplink));
        wait.until(ExpectedConditions.elementToBeClickable(signuplink));
    }

    /**
     * Clicks the Signup / Login link.
     */
    public void clickSignupLogin() {
        signuplink.click();
    }
    
    /**
     * Enters the email into the email field.
     */
    public void enterEmail(String email) {
        // Wait for the field to be visible after clicking the link
        wait.until(ExpectedConditions.visibilityOf(emailfld)); 
        emailfld.clear();
        emailfld.sendKeys(email);
    }

    /**
     * Enters the password into the password field.
     */
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    /**
     * Clicks the Login button.
     */
    public void clickLogin() {
    	loginButton.click();
    }
    
   
    public boolean isUserLoggedIn() {
        
        // Checks if the element is visible on the page (WebDriverWait handles the time)
        wait.until(ExpectedConditions.visibilityOf(userloginLink)); 
        
        // Returns TRUE if visible, FALSE if not (or if wait times out)
        return userloginLink.isDisplayed(); 
    }
    

 // 2. Method to return the full text for assertion
    public String getLoggedInText() {
        wait.until(ExpectedConditions.visibilityOf(userloginLink));
        return userloginLink.getText(); 
    }
   
    /**
     * Retrieves the text of the invalid login message.
     */
    public String getInvalidLoginMessage() {
       wait.until(ExpectedConditions.visibilityOf(invalidmsg));
       return invalidmsg.getText();
   }
}