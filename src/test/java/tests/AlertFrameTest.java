package tests;

import base.BaseTest;
import base.DriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlertFrameTest extends BaseTest {

    private static final String URL = "https://testautomationpractice.blogspot.com/";

    @Test
    public void simpleAlertTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement alertBtn = driver.findElement(By.id("alertBtn"));

        alertBtn.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String text = alert.getText();
        System.out.println(text);
        Assert.assertFalse(text.isBlank(), "Alert text is empty");

        alert.accept();
    }

    @Test
    public void confirmAlertTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement confirmBtn = driver.findElement(By.id("confirmBtn"));
        WebElement result = driver.findElement(By.id("demo"));

        confirmBtn.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();

        Assert.assertTrue(result.getText().contains("Cancel"),
                "Result was: " + result.getText());
    }

    @Test
    public void promptAlertTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement promptBtn = driver.findElement(By.id("promptBtn"));
        WebElement result = driver.findElement(By.id("demo"));

        promptBtn.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Guru");
        alert.accept();

        Assert.assertTrue(result.getText().contains("Guru"),
                "Result was: " + result.getText());
    }


}