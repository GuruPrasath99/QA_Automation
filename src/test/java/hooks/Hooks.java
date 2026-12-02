package hooks;

import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utils.ConfigFile;
import utils.ConfigReader;

public class Hooks {

    @Before
    public void setUp() throws Exception {
        ConfigReader config = ConfigReader.getInstance();
       String browser=  config.getPropValue(ConfigFile.CONFIG,"browser");
        WebDriver driver = DriverFactory.createDriver(browser);
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        WebDriver driver = DriverFactory.getDriver();
        if(driver!=null) {
            driver.quit();
        }
        DriverFactory.removeDriver();
    }
}