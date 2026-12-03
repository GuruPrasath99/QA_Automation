package stepdefinitions;

import base.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.AmazonPage;

import java.util.List;
import java.util.Map;

public class AmazonSteps {

    private AmazonPage amazon;

    private AmazonPage page() {
        if (amazon == null) {
            WebDriver driver = DriverFactory.getDriver();
            amazon = new AmazonPage(driver);
        }
        return amazon;
    }

    @Given("the user opens Amazon")
    public void the_user_opens_amazon() {
        page().open();
        page().continueShopping();
    }

    @When("the user searches for {string}")
    public void the_user_searches_for(String product) {
        page().search(product);
    }

    @Then("search results are displayed")
    public void search_results_are_displayed() {
        int total = page().getResultCount();
        Assert.assertTrue(total > 0, "No search results found");
    }


    @When("the user enters these login details")
    public void theUserEntersTheseLoginDetails(DataTable table) {
        List<Map<String,String>> map = table.asMaps();
        for(Map<String,String> t:map)
        {
            String user = t.get("username");
            String pass = t.get("password");
            System.out.println("Username is "+user +" password is "+pass);
        }
    }
}