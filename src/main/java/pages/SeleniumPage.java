package pages;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverManager;
import java.time.Duration;

import report.ExtentManager;

public class SeleniumPage {

	WebDriver driver = DriverManager.getDriver();
	
	public SeleniumPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	public void openPage(String url) {
		driver.get(url);
		try {
			Thread.sleep(7000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // Wait for 2 seconds to allow the page to load
	}
	
	@FindBy(xpath="//div[@class='card-body']/h5[contains(text(),'Elements')]")
	public WebElement element1;
	public void click() {
		try {
			WebElement element1 = waitforElement(this.element1);
			scrolltoView(element1);
			element1.click();
			ExtentManager.getTest().info("Entered username and clicked login");
			ExtentManager.getTest().pass("Entered username and clicked login");
		}catch(Exception e) {
			ExtentManager.fail(e.toString());
		}
		
		
	}
	public WebElement explicitWaitElement(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(200));
		return wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	public WebElement waitforElement(WebElement element) {
		// Implement your wait logic here, e.g., WebDriverWait
		 Wait<WebDriver> wait = new FluentWait<>(driver)
	                .withTimeout(Duration.ofSeconds(300))          // Maximum wait time
	                .pollingEvery(Duration.ofMillis(500))         // Check every 500ms
	                .ignoring(NoSuchElementException.class)       // Ignore if not yet in DOM
	                .ignoring(StaleElementReferenceException.class);
		
		return wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void scrolltoView(WebElement ele) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", ele);
		
	}
	
}
