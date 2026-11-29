package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigFile;
import utils.ConfigReader;

import java.time.Duration;

public class BaseTest {
    protected ConfigReader config;
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() throws Exception {

        config = ConfigReader.getInstance();  // get the shared instance once
        driver = DriverFactory.createDriver(config.getPropValue(ConfigFile.CONFIG,"browser"));
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    }

    @AfterMethod
    public void tearDown() throws Exception
    {
        if (driver != null) {
            driver.quit();
        }
        DriverFactory.removeDriver();
    }
}