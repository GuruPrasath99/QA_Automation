package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AmazonPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private String parentWindow;

    private final By searchBox       = By.id("twotabsearchtextbox");
    private final By searchButton    = By.id("nav-search-submit-button");
    private final By results         = By.xpath("//div[@data-component-type='s-search-result']");
    private final By resultTitle     = By.xpath(".//h2");
    private final By firstResultLink = By.xpath("(//div[@data-component-type='s-search-result']//a[.//h2])[1]");
    private final By price           = By.cssSelector("#corePriceDisplay_desktop_feature_div .a-price-whole");

    public AmazonPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://www.amazon.in/");
    }

    public void search(String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).sendKeys(text);
        driver.findElement(searchButton).click();
    }

    public int getResultCount() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(results)).size();
    }

    public List<String> getNonSponsoredTitles() {
        List<String> titles = new ArrayList<>();
        for (WebElement item : wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(results))) {
            if (!item.getText().contains("Sponsored")) {
                titles.add(item.findElement(resultTitle).getText().trim());
            }
        }
        return titles;
    }

    public void openFirstResult() {
        parentWindow = driver.getWindowHandle();
        int before = driver.getWindowHandles().size();
        wait.until(ExpectedConditions.elementToBeClickable(firstResultLink)).click();
        wait.until(d -> d.getWindowHandles().size() > before || !d.getCurrentUrl().contains("/s?"));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    public String getPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(price)).getText();
    }

    public boolean isInNewTab() {
        return !driver.getWindowHandle().equals(parentWindow);
    }

    public void continueShopping()
    {
        By continueShopping = By.xpath("//button[@type='submit']");
        List<WebElement> btn = driver.findElements(continueShopping);
        if (!btn.isEmpty()) {
            btn.getFirst().click();
        }    }

    public void closeTabAndReturn() {
        driver.close();
        driver.switchTo().window(parentWindow);
    }
}