package utils;

import base.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("STARTED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASSED: " + result.getMethod().getMethodName());
    }

    @Override
 public void onTestFailure(ITestResult result)
 {
     WebDriver driver = DriverFactory.getDriver();

     if (driver == null) {
         return;                                   // setup failed, no browser to capture
     }

     try {
     File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

     String TimeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
     String testName = result.getMethod().getMethodName();
     String fileName = testName + "_" + TimeStamp + ".png";

     Path folder = Paths.get("screenshots");
     Files.createDirectories(folder);

     Path target = folder.resolve(fileName);
     Files.copy(src.toPath(), target);

     System.out.println("Screenshot saved: " + target.toAbsolutePath());
 } catch (IOException e) {
        System.out.println("Could not save screenshot: " + e.getMessage());
    }
 }
}
