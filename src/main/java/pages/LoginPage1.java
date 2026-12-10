package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import driver.BaseTest;

public class LoginPage1 {
    //private Page page;
    private BaseTest baseTest = new BaseTest();
    private Page page = baseTest.getPage();

    // Locators
    private Locator elementsCard = page.locator("//h5[text()='Elements']");
    private Locator textBoxOption = page.locator("//span[text()='Text Box']");
    
    public LoginPage1(Page page) {
        this.page = page;
    }

    public void navigateTo() {
        page.navigate("https://demoqa.com/");
    }

    public void clickElements() {
        elementsCard.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        elementsCard.click();
    }

    public boolean isTextBoxVisible() {
        textBoxOption.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return textBoxOption.isVisible();
    }
}
