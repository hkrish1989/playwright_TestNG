package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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

    @Test(groups = {"Playwright1111"})
    void testSuccessfulLogin() {
    	//baseTest.setUp(); // Initialize Playwright, Browser, Context, and Page for this thread
    	Page page = baseTest.getPage();// Get the thread-specific Page instance
    	LoginPage loginPage = new LoginPage(page);
    	loginPage.navigateTo("https://demoqa.com/elements");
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
    	loginPage.navigateTo("https://demoqa.com/elements");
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
    @Test
    public void hashsetTest() {
    	HashSet<Integer> hs = new HashSet<>();
    	hs.add(45);
    	hs.add(56);
    	hs.add(45);
    	System.out.println("HashSet contents: " + hs);
    	Iterator<Integer> it = hs.iterator();
    	while(it.hasNext()) {
    		System.out.println("HashSet element: " + it.next());
    	}
    	for(Integer num : hs) {
    		System.out.println("HashSet element using for-each: " + num);
    	}
    	
    	Map<Character, Integer> hm = new HashMap<>();
    	String input = "harikrishnan";
    	for(char ch : input.toCharArray()) {
    		
    		hm.put(ch, hm.getOrDefault(ch, 0)+1);
    		
    	}
    	System.out.println("HashMap contents: " + hm);
    	String str1 = "listen";
    	String str2 = "silent";
    	if(str1.length() != str2.length()) {
			System.out.println("Not anagrams");
    	}
    	
    	Map<Character, Integer> map1 = new HashMap<>();
    	for(char ch : str1.toCharArray()) {
			map1.put(ch, map1.getOrDefault(ch, 0)+1);
		}
    	System.out.println("Before processing both strings, map contents: " + map1);
    	for(char ch : str2.toCharArray()) {
    		map1.put(ch, map1.getOrDefault(ch, 0)-1);
    		if(map1.get(ch) == 0) {
				map1.remove(ch);
			}
    	}
    	if(map1.isEmpty()) {
    		System.out.println("Both the string are anagram: " + map1);
    	}else {
    		System.out.println("After processing both strings, map contents: " + map1);
    	}
    	
    	
    	int[] nums = {5,4,2,6,7,8,9};
    	int target = 9;
    	
    	Map<Integer, Integer> numMap = new HashMap<>();
    	for(int i=0; i<nums.length; i++) {
			int complement = target - nums[i];
			if(numMap.containsKey(complement)) {
				System.out.println("Pair found: " + nums[i] + " and " + complement);
				System.out.println("Indices: " + i + " and " + numMap.get(complement));
			}
			numMap.put(nums[i], i);
		}
    	System.out.println("Final numMap contents: " + numMap);
    	
    	String sentence = "java is great and java is powerful";
    	String sample = sentence.toLowerCase();
    	Map<String, Integer> wordCountMap = new HashMap<>();
    	for(String word : sample.split(" ")) {
    		
    		wordCountMap.put(word, wordCountMap.getOrDefault(word, 0)+1);
    	}
    	System.out.println("Word count map: " + wordCountMap);
    	
    	int[] arr = {25,10,20};
    	List<Integer> list = new ArrayList<>();
    	for(int num : arr) {
    		list.add(num);
    	}
    	Collections.sort(list);
    	System.out.println("Sorted list: " + list);
    	int totalSum = 0;
    	while(list.size()>1) {
    		Collections.sort(list);
    		int first = list.remove(0);
    		int second = list.remove(0);
    		int sum = first + second;
    		totalSum += sum;
    		list.add(sum);
    	}
    	System.out.println("Last value: " + list);
    	
    	int[] freq = new int[26]; // For lowercase 'a' to 'z'
    	String a="abcde";
    	String b = "cdefg";

        for (char ch : a.toCharArray()) freq[ch - 'a']++;
        for (char ch : b.toCharArray()) freq[ch - 'a']--;

        int deletions = 0;
        for (int count : freq) {
            deletions += Math.abs(count); // Sum of unmatched character differences
        }
        for (int count : freq) {
        	 System.out.println("Character difference count: " + count);
        }
    	
        System.out.println("Minimum deletions to make anagrams: " + deletions);
    }
    
    
    
    /*
    @AfterClass
    void tearDown() {
        browser.close();
        playwright.close();
    }
    */
}
