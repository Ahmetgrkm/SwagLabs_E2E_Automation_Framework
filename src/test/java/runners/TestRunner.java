package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefs", "hooks"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true,
        tags = "@checkout or @smoke"
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // AbstractTestNGCucumberTests, TestNG ile Cucumber senaryolarını çalıştırır.
}
