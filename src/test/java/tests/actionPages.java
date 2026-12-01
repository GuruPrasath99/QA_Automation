package tests;

import base.BaseTest;
import base.DriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
                By.xpath("//div[@class='dropdown-content']//a[1]")));
        Assert.assertTrue(subItem.isDisplayed(), "Sub-menu not displayed after hover");
    }

    @Test
    public void doubleClickTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        Actions a = new Actions(driver);

        WebElement field1 = driver.findElement(By.id("field1"));
        WebElement field2 = driver.findElement(By.id("field2"));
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

        WebElement draggable = driver.findElement(By.id("draggable"));
        WebElement droppable = driver.findElement(By.id("droppable"));

        String beforeText = droppable.getText();
        a.dragAndDrop(draggable, droppable).perform();
        String afterText = droppable.getText();

        Assert.assertNotEquals(afterText, beforeText, "Drop did not change the target");
    }

    @Test
    public void keyboardShortcutsTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        Actions a = new Actions(driver);
        WebElement field1 = driver.findElement(By.id("field1"));
        WebElement field2 = driver.findElement(By.id("field2"));

        // keyDown/keyUp: Shift + typing gives capitals
        field1.clear();
        a.click(field1).keyDown(Keys.SHIFT).sendKeys("guru").keyUp(Keys.SHIFT).perform();
        Assert.assertEquals(field1.getAttribute("value"), "GURU");

        // Ctrl+A, Ctrl+C on field1, then Ctrl+V into field2
        a.click(field1).keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).perform();
        field2.clear();
        a.click(field2).keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
        Assert.assertEquals(field2.getAttribute("value"), "GURU");
    }

    @Test
    public void clickHoldMoveReleaseTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        Actions a = new Actions(driver);
        WebElement draggable = driver.findElement(By.id("draggable"));
        WebElement droppable = driver.findElement(By.id("droppable"));

        String before = droppable.getText();
        a.clickAndHold(draggable).moveToElement(droppable).release().perform();
        Assert.assertNotEquals(droppable.getText(), before);
    }

    @Test
    public void dragAndDropByOffsetTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        Actions a = new Actions(driver);
        WebElement draggable = driver.findElement(By.id("draggable"));
        WebElement droppable = driver.findElement(By.id("droppable"));

        // bring the draggable into the visible window before the offset drag
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", draggable);

        int dx = droppable.getLocation().getX() - draggable.getLocation().getX();
        int dy = droppable.getLocation().getY() - draggable.getLocation().getY();
        String before = droppable.getText();
        a.dragAndDropBy(draggable, dx, dy).perform();
        Assert.assertNotEquals(droppable.getText(), before);
    }

    @Test
    public void scrollToElementTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(URL);
        WebElement copyBtn = driver.findElement(By.xpath("//button[text()='Copy Text']"));
        new Actions(driver).scrollToElement(copyBtn).perform();   // Selenium 4
        Assert.assertTrue(copyBtn.isDisplayed());
    }

    @Test
    public void rightClickTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://the-internet.herokuapp.com/context_menu");
        WebElement box = driver.findElement(By.id("hot-spot"));
        new Actions(driver).contextClick(box).perform();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert.getText(), "You selected a context menu");
        alert.accept();
    }
}