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

import java.net.URI;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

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

    public static WebDriver createDeviceDriver() throws Exception {

        ConfigReader config = ConfigReader.getInstance();

        String platform = config.getPropValue(ConfigFile.CONFIG,"platform");

        String appiumUrl = config.getPropValue(ConfigFile.CONFIG,"appiumUrl");

        WebDriver driver;

        switch(platform.toLowerCase())

        {
            case "android":
                UiAutomator2Options androidOptions = new UiAutomator2Options();

                androidOptions.setPlatformName("Android");

                androidOptions.setAutomationName("UiAutomator2");

                androidOptions.setDeviceName("Pixel 8");

                androidOptions.setPlatformVersion("15");

                driver = new AndroidDriver(URI.create(appiumUrl).toURL(),androidOptions);

                break;

            case "ios":

                XCUITestOptions xcuiTestOptions = new XCUITestOptions();

                xcuiTestOptions.setPlatformName("ios");

                xcuiTestOptions.setAutomationName("XCUITest");

                xcuiTestOptions.setDeviceName("ios 18");

                xcuiTestOptions.setPlatformVersion("18");

                xcuiTestOptions.setBundleId("");

                driver = new IOSDriver(URI.create(appiumUrl).toURL(),xcuiTestOptions);

                break;

            default:
                throw new RuntimeException("Devices are not supported");

        }

        DRIVER.set(driver);

        return driver;
    }

    public static WebDriver getDriver() {
       return DRIVER.get();
    }

    public static void removeDriver() {
        DRIVER.remove();      // clears this thread's slot in the ThreadLocal
    }

}
