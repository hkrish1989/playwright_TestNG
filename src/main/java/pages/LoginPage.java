package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;

import driver.BaseTest;

public class LoginPage {
    // 1. Declare the Playwright Page and Locators
	BaseTest baseTest = new BaseTest();
	//Page page = baseTest.getPage();
	private Page page = baseTest.getPage();
    public LoginPage(Page page) {
    	this.page=page;
    }
    Locator element1 = page.locator("//div/h5[contains(text(),'Elements')]");
    Locator textboxbtn = page.locator("//span[contains(text(),'Text Box')]");
    Locator usernameInput = page.locator("//input[@id = 'userName']");
    Locator emailtxt = page.locator("//input[@id = 'userEmail']");
    Locator currentAddress = page.locator("//textarea[@id = 'currentAddress']");
  
   /*
    public LoginPage() {
        //this.page = page;
        element1 = page.locator("//div/h5[contains(text(),'Elements')]");
        textboxbtn = page.locator("//span[contains(text(),'Text Box')]");
        usernameInput = page.locator("//input[@id = 'userName']");
        emailtxt = page.locator("//input[@id = 'userEmail']");
        currentAddress = page.locator("//textarea[@id = 'currentAddress']");
        //this.passwordInput = page.locator("#password");
        //this.loginButton = page.locator("button#login-submit");
    }
*/
   
    public void navigateTo() {
        page.navigate("https://demoqa.com/");
    }

    public void waitForElement(Locator element) {
		element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.ATTACHED));
		page.waitForTimeout(2000); // Wait for 2 seconds to ensure the element is fully loaded
		
	}
    public void login(String username, String address) throws InterruptedException {
    	
    	waitForElement(element1);
		element1.click();
		waitForElement(textboxbtn);
		textboxbtn.click();
		waitForElement(usernameInput);
		usernameInput.fill(username);
		emailtxt.fill("test@gmail.com");
		currentAddress.fill(address);
		
    }
    public void allPLaywrightMethods() {
		//page.navigate("https://demoqa.com/");
		page.goBack();
		page.goForward();
		page.reload();
		page.waitForTimeout(2000);
		//page.screenshot(new Page.ScreenshotOptions().setPath("screenshot.png"));
		String pageTitle = page.title();
		System.out.println("Page Title: " + pageTitle);
		String pageUrl = page.url();
		System.out.println("Page URL: " + pageUrl);
		page.content(); // Get the HTML content of the page
		page.setViewportSize(1280, 720); // Set the viewport size
		
		
		element1.fill("test");
		element1.click();
		element1.dblclick();
		element1.hover();
		element1.scrollIntoViewIfNeeded();
		/*
		• locator.hover() / focus(). Hovers the mouse over or focuses on an element.
		• locator.dragTo(targetLocator). Drags the element and drops it onto a target element.
		• locator.setInputFiles(paths). Uploads single or multiple files to a file input.
		• locator.scrollIntoViewIfNeeded()
		*/
		
		element1.innerText(); // Get the inner text of the element
		element1.inputValue(); // Get the value of an input element
		element1.isVisible(); // Check if the element is visible
		element1.isEnabled(); // Check if the element is enabled
		element1.isChecked(); // Check if a checkbox or radio button is checked
		
		
	}
    
    
}
