package tests;

import base.BaseTest;
import base.DriverFactory;          // use your own package for DriverFactory
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class WebTableTest extends BaseTest {

    @Test
    public void webTableTest() {
        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));   // wait time: 10 s
        driver.get("https://testautomationpractice.blogspot.com/");

 /*       // ---------- 1. Print all rows ----------
        By rowsBy = By.xpath("(//table[@name='BookTable']//tbody//tr)");        // all rows of BookTable
        By headersBy = By.xpath("(//table[@name='BookTable']//tbody//tr//th)");     // header cells (th)

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(rowsBy));
        List<WebElement> rows = driver.findElements(rowsBy);
        int colCount = driver.findElements(headersBy).size();

        List<WebElement> headers = driver.findElements(headersBy);
        for (WebElement header : headers) {
            System.out.print(header.getText() + " | ");
        }
        System.out.println();

        for (int r = 2; r < rows.size(); r++) {
            for (int c = 1; c < colCount; c++) {
                String text = driver.findElement(By.xpath("(//table[@name='BookTable']//tbody//tr)" + "["+r+"]//td"+"["+c+"]")).getText();
                System.out.print(text + " | ");
            }
            System.out.println();
        }*/



        // Task 4 : Pagination

        By productRowsBy = By.xpath("//table[@id='productTable']//tbody/tr");
        By nameBy = By.xpath("//table[@id='productTable']//tbody/tr[1]/td[2]");
        By pageLinksBy = By.xpath("//ul[@id='pagination']//a");
        List<String> names = new ArrayList<>();

        int pages = driver.findElements(pageLinksBy).size();

        for (int p = 0; p < pages; p++) {
            String before = driver.findElement(nameBy).getText();   // first product on the old page

            driver.findElements(pageLinksBy).get(p).click();         // re-find to avoid stale elements

            if (p > 0) {                                             // wait until the page content changes
                wait.until(d -> !d.findElement(nameBy).getText().equals(before));
            }

            for (WebElement row : driver.findElements(productRowsBy)) {
                names.add(row.findElement(By.xpath("./td[2]")).getText());
            }
        }

        System.out.println("Total products: " + names.size());
        System.out.println(names);
    }
}