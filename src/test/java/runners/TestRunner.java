package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",glue = {"stepdefinitions","hooks"}
        ,plugin = {"pretty","html:reports/cucumber-report.html","json:reports/cucumber.json"},
        monochrome = true , tags ="@smoke or @regression"
)

public class TestRunner extends AbstractTestNGCucumberTests {

}
