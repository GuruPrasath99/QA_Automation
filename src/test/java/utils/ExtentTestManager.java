package utils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentTestManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() throws Exception {

        if(extent==null) {
            extent = new ExtentReports();

            extent.setSystemInfo("Browser",
                    ConfigReader.getInstance().getPropValue(ConfigFile.CONFIG, "browser"));
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/TestReport.html");
            sparkReporter.config().setReportName("QA Automation Report");
            extent.attachReporter(sparkReporter);
        }
        return extent;

    }




}
