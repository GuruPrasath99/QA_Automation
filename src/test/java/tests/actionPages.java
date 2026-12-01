package tests;

import base.BaseTest;
import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class actionPages extends BaseTest {

    private static final String URL = "https://testautomationpractice.blogspot.com/";

    @Test
    public void hoverTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        Actions a = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement pointMe = driver.findElement(By.xpath("//button[text()='Point Me']"));
        a.moveToElement(pointMe).perform();

        WebElement subItem = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='dropdown-content']//a[1]")));   // unverified
        Assert.assertTrue(subItem.isDisplayed(), "Sub-menu not displayed after hover");
    }

    @Test
    public void doubleClickTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        Actions a = new Actions(driver);

        WebElement field1  = driver.findElement(By.id("field1"));       // unverified
        WebElement field2  = driver.findElement(By.id("field2"));       // unverified
        WebElement copyBtn = driver.findElement(By.xpath("//button[text()='Copy Text']"));

        field1.clear();
        a.click(field1).sendKeys("Guru").perform();
        a.doubleClick(copyBtn).perform();

        Assert.assertEquals(field2.getAttribute("value"), "Guru");
    }

    @Test
    public void dragAndDropTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        Actions a = new Actions(driver);

        WebElement draggable = driver.findElement(By.id("draggable"));  // unverified
        WebElement droppable = driver.findElement(By.id("droppable"));  // unverified

        String beforeText = droppable.getText();
        a.dragAndDrop(draggable, droppable).perform();
        String afterText = droppable.getText();

        Assert.assertNotEquals(afterText, beforeText, "Drop did not change the target");
    }
}