package utils;

import base.DriverFactory;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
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

    private ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();
        System.out.println("STARTED: " + result.getMethod().getMethodName());
        try
        {
            extentTest.set(ExtentTestManager.getInstance().createTest(testName));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASSED: " + result.getMethod().getMethodName());
        extentTest.get().pass("Test Passed");
    }

    @Override
 public void onTestFailure(ITestResult result)
 {
     extentTest.get().fail(result.getThrowable());   // always, first line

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

         extentTest.get().addScreenCaptureFromPath(target.toAbsolutePath().toString());


     } catch (IOException e) {
        System.out.println("Could not save screenshot: " + e.getMessage());
    }
 }

    @Override
    public void onTestSkipped(ITestResult result) {                          // NEW
        extentTest.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {                             // NEW
        try {
            ExtentTestManager.getInstance().flush();                         // writes the HTML file
        } catch (Exception e) {
            System.out.println("Could not write report: " + e.getMessage());
        }
    }

}
