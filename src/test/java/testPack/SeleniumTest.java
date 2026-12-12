package testPack;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import dataproviders.TestDataProviders;
import driver.DriverManager;
import pages.SeleniumPage;

public class SeleniumTest {
	
	
	
	

	@Test(groups = {"SeleniumTests2"},dataProvider = "loginData",dataProviderClass = TestDataProviders.class)
	public void newTest1(Map<String, String> data) {
		String username = data.get("username");
	    String password = data.get("password");
	    System.out.println(username + "password "+password);
		SeleniumPage seleniumPage = new SeleniumPage(DriverManager.getDriver());
		seleniumPage.openPage("https://demoqa.com/");
		seleniumPage.click();
	}

	@Test(groups = {"SeleniumTests2"})
	public void newTest2() {
		SeleniumPage seleniumPage = new SeleniumPage(DriverManager.getDriver());
		seleniumPage.openPage("https://demoqa.com/");
		seleniumPage.click();
	}

	@Test(groups = {"SeleniumTests1"})
	public void newTest3() {
		SeleniumPage seleniumPage = new SeleniumPage(DriverManager.getDriver());
		seleniumPage.openPage("https://demoqa.com/");	
		seleniumPage.click();
	}

	@Test(groups = {"SeleniumTests"})
	public void newTest4() {
		SeleniumPage seleniumPage = new SeleniumPage(DriverManager.getDriver());
		seleniumPage.openPage("https://demoqa.com/");	
	}

	@Test(groups = {"SeleniumTests"})
	public void newTest5() {
		SeleniumPage seleniumPage = new SeleniumPage(DriverManager.getDriver());
		seleniumPage.openPage("https://demoqa.com/");	
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverManager.quitDriver();
	}
}
