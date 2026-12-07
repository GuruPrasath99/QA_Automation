package tests;

import base.BaseTest;
import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;


import java.util.List;

public class dynamicWebtable extends BaseTest {

    @Test
    public void webTableTest() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

       List<WebElement> Headers  = driver.findElements(By.xpath(("//*[@id='taskTable']/thead/tr/th")));

       int CPUColumn = -1;
       for(WebElement el:Headers)
       {
           CPUColumn++;
           if((el.getText().toLowerCase().contains("cpu")))
           {
               break;
           }
           System.out.print(CPUColumn);

       }
       System.out.println();

//       for(int row = 2;r<)

        List<WebElement> bodyRow = driver.findElements(By.xpath("//tbody[@id='rows']//child::tr"));

        int rowNum = bodyRow.size();

        List<WebElement> bodyCol = driver.findElements(By.xpath("(//tbody[@id='rows']//child::tr)[1]//td"));

        int colNum = bodyCol.size();

        for(int i =1;i<=rowNum;i++)
        {
          for(int j=1;j<=colNum;j++)
          {

              String xpath = "(//tbody[@id='rows']//child::tr)"+"["+i+"]"+"//td"+"["+j+"]";
              System.out.print( "|" + driver.findElement(By.xpath(xpath)).getText());
          }
          System.out.println();
        }
    }
}
