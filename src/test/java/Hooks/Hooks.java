package Hooks;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

	public class Hooks {      //initialising the driver 
	    public static WebDriver driver;
	    public static WebDriver wait;
	    
	
	@Before
	public void setupBrowser() { // automatically assigns the driver 
        WebDriverManager.chromedriver().setup(); // Initialize WebDriver using WebDriverManager
        driver = new ChromeDriver();  
        driver.manage().window().maximize();  // Maximize the window
        driver.get("https://automationexercise.com/");   // url
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

 

    @After
    public void teardownScenario() { //closing after test
        if (driver != null) {
            driver.quit();
            }
        }
	}   