package listeners;



import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.microsoft.playwright.Page;
import org.testng.ITestListener;
import org.testng.ITestResult;
import report.AiFailureAnalyzer;
import report.DomExtractor;
import report.ExtentManager;
import driver.BaseTest;

import java.util.Base64;

public class AiTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Page page = BaseTest.getPage();
        ExtentTest extentTest = ExtentManager.getTest();

        if (extentTest == null) return;

        Throwable throwable = result.getThrowable();
        String errorMessage = (throwable != null) ? throwable.getMessage() : "Unknown failure";
        extentTest.fail(throwable);

        if (page != null && !page.isClosed()) {
            // 1. Attach Screenshot
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(false));
            String base64Img = Base64.getEncoder().encodeToString(screenshot);
            extentTest.addScreenCaptureFromBase64String(base64Img, "Failure Screenshot");

            // 2. Gather Context (URL + Trimmed DOM up to 4,000 chars)
            String currentUrl = page.url();
            String trimmedDom = DomExtractor.getTrimmedBody(page, 4000);

            // 3. Call Gemini & Attach Diagnosis to ExtentReport
            String aiSummary = AiFailureAnalyzer.diagnose(
                    result.getName(),
                    errorMessage,
                    currentUrl,
                    trimmedDom
            );
            System.out.println("AI Diagnosis: " + aiSummary);	
            extentTest.log(Status.INFO, "<b>🤖 AI Root-Cause Analysis:</b>");
            extentTest.log(Status.INFO, MarkupHelper.createCodeBlock(aiSummary));
        }
    }
}
