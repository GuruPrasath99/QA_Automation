package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import utils.ConfigFile;
import utils.ConfigReader;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver createDriver(String browser) throws Exception {
        WebDriver webDriver;

        boolean headless = Boolean.parseBoolean(
                ConfigReader.getInstance().getPropValue(ConfigFile.CONFIG, "headless"));

        switch(browser.toLowerCase()){
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if(headless) {
                    chromeOptions.addArguments("--headless=new");
                }
                chromeOptions.addArguments("--window-size=1920,1080");
                webDriver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if(headless) {
                    firefoxOptions.addArguments("-headless", "--width=1920", "--height=1080");
                }
                webDriver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if(headless) {
                    edgeOptions.addArguments("--headless=new");
                }
                edgeOptions.addArguments("--window-size=1920,1080");
                webDriver = new EdgeDriver(edgeOptions);
                break;
            default: throw new RuntimeException("Unsupported browser: " + browser);
        }

        DRIVER.set(webDriver);
        return webDriver;
    }

    public static WebDriver getDriver() {
       return DRIVER.get();
    }

    public static void removeDriver() {
        DRIVER.remove();      // clears this thread's slot in the ThreadLocal
    }

}
