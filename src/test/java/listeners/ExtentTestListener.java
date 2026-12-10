package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import driver.DriverManager; // Your existing ThreadLocal WebDriver class
import report.ExtentManager;

public class ExtentTestListener implements ITestListener {
    private static final ExtentReports extent = ExtentManager.getExtentReports();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        ExtentManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().log(Status.PASS, "Test Passed");
        ExtentManager.unload();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.getTest().fail(result.getThrowable());
        AiTestListener aiListener = new AiTestListener();
        aiListener.onTestFailure(result);  // Call the AI listener for additional analysis
        // Attach Base64 screenshot on failure
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            ExtentManager.getTest().addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
        }
        ExtentManager.unload();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.getTest().log(Status.SKIP, "Test Skipped");
        ExtentManager.unload();
    }
 

    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // Mandatory to write the HTML report
    }
}
