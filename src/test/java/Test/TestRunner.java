package Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    // The path to your feature files
    features = "src/test/resources/Features", 
    
    // FIX: Include BOTH the StepDefinitions and Hooks packages in the glue array
    glue = {"StepDefinitions", "Hooks"}, 
    
    // Generates reports in various formats
    plugin = {
        "pretty",
        "html:Report1"}
       
   
)

public class TestRunner extends AbstractTestNGCucumberTests {
    // ... (rest of the class)
}