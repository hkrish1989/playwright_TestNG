package report;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import driver.DriverManager;

public class ExtentManager {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    public static synchronized ExtentReports getExtentReports() {
        if (extent == null) {
        	String timedata = String.valueOf(System.currentTimeMillis());
        	String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentFolder/ExtentReport"+timedata+".html");
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Playwright Automation Report");
            spark.config().setReportName("Regression Test Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "Playwright Java");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }
        return extent;
    }

    public static void setTest(ExtentTest test) {
        testThread.set(test);
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }
  
    public static void fail(String validation) {
    	WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            ExtentManager.getTest().fail("Exception occurred while clicking element: " + validation, 
            		MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot, "Click Failure")
            		.build());
            //ExtentManager.getTest().addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
        }
    }
    
    public static void unload() {
        testThread.remove();
    }
}
