package base;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigFile;
import utils.ConfigReader;


public class BaseTest {
    protected ConfigReader config;
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() throws Exception {

        config = ConfigReader.getInstance();  // get the shared instance once
        driver = DriverFactory.createDriver(config.getPropValue(ConfigFile.CONFIG,"browser"));
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown()
    {
        if (driver != null) {
            driver.quit();
        }
        DriverFactory.removeDriver();
    }
}