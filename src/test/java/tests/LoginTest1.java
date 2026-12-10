package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.microsoft.playwright.Page;
import driver.BaseTest;
import pages.LoginPage1;

public class LoginTest1 {
    private BaseTest baseTest = new BaseTest();

    @BeforeMethod
    public void setUp() {
        baseTest.setUp();
    }

    @AfterMethod
    public void tearDown() {
        baseTest.tearDown();
    }

    @Test
    public void testTextBoxOptionAvailability() {
        Page page = baseTest.getPage();
        LoginPage1 loginPage1 = new LoginPage1(page);
        
        loginPage1.navigateTo();
        loginPage1.clickElements();
        
        boolean isTextBoxVisible = loginPage1.isTextBoxVisible();
        Assert.assertTrue(isTextBoxVisible, "Text Box option should be visible after clicking Elements");
    }
}
