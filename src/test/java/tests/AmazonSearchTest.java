package tests;

import base.BaseTest;
import base.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AmazonPage;

import java.util.List;

public class AmazonSearchTest extends BaseTest {

    @Test
    public void searchIphoneAndCheckPrice() throws Exception {
        WebDriver driver = DriverFactory.getDriver();
        AmazonPage amazon = new AmazonPage(driver);

        amazon.open();
        amazon.search("iphone 15");

        int total = amazon.getResultCount();
        List<String> titles = amazon.getNonSponsoredTitles();
        titles.forEach(System.out::println);
        System.out.println("Total: " + total + " | Non-sponsored: " + titles.size());
        Assert.assertTrue(total > 0, "No search results found");

        amazon.openFirstResult();
        String price = amazon.getPrice();
        System.out.println("Price is " + price);
        Assert.assertFalse(price.isBlank(), "Price not displayed");

        if (amazon.isInNewTab()) {
            int before = driver.getWindowHandles().size();
            amazon.closeTabAndReturn();
            Assert.assertEquals(driver.getWindowHandles().size(), before - 1, "Child tab did not close");
        }
    }
}