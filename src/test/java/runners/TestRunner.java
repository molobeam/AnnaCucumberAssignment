package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/Features",
        glue = {"stepsDefinitions"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
        
)

public class TestRunner extends AbstractTestNGCucumberTests {
    // empty - uses AbstractTestNGCucumberTests to run Cucumber with TestNG
}

