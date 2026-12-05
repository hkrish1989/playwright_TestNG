package tests;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import com.microsoft.playwright.*;

import driver.BaseTest;
import pages.LoginPage;

public class LoginTest {
    private Playwright playwright;
    private Browser browser;
   // private Page page;
    //private LoginPage loginPage;
    BaseTest baseTest = new BaseTest();

    @BeforeMethod
    public void childsetUp() {
    	baseTest.setUp(); // Allocates clean instance for current thread
    }
    @AfterMethod
    public void closeAll() {
    	baseTest.tearDown(); // Cleans up resources for current thread

    }

    @Test
    void testSuccessfulLogin() {
    	//baseTest.setUp(); // Initialize Playwright, Browser, Context, and Page for this thread
    	Page page = baseTest.getPage();// Get the thread-specific Page instance
    	LoginPage loginPage = new LoginPage(page);
    	loginPage.navigateTo();
        try {
			loginPage.login("First Name", "Address detaisl from method 1");
		
			//page.waitForTimeout(5000); // Wait for 2 seconds to observe the result
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    @Test
    void testSuccessfulLogin2() {
    	
    	//baseTest.setUp(); // Initialize Playwright, Browser, Context, and Page for this thread
    	Page page = baseTest.getPage();// Get the thread-specific Page instance
    	LoginPage loginPage = new LoginPage(page);
    	loginPage.navigateTo();
        try {
        	loginPage.login("Second Name", "Address details from method 22");
			page.waitForTimeout(5000); // Wait for 2 seconds to observe the result
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
      
    }
    
    @Test
    public void mapValidation() {
    	String input = "swiss";
        Map<Character, Integer> map = new LinkedHashMap<>();

        // Step 1: Count occurrences while keeping insertion order
        for (char ch : input.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find the first entry with count == 1
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First non-repeating character: " + entry.getKey());
                break;
            }
        }
        
        
        
        input = "automation";
        Map<Character, Integer> countMap = new HashMap<>();

        for (char ch : input.toCharArray()) {
            countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
        }

        // Print results
        for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    
    }
    /*
    @AfterClass
    void tearDown() {
        browser.close();
        playwright.close();
    }
    */
}
