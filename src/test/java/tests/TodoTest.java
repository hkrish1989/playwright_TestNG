package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.microsoft.playwright.Page;
import driver.BaseTest;
import pages.TodoPage;

public class TodoTest {
    BaseTest baseTest = new BaseTest();

    @BeforeMethod
    public void setUp() {
        baseTest.setUp();
    }

    @AfterMethod
    public void tearDown() {
        baseTest.tearDown();
    }

    @Test
    public void testAddAndCompleteTodo() {
        Page page = baseTest.getPage();
        TodoPage todoPage = new TodoPage(page);

        todoPage.navigateTo();
        
        // Add tasks
        todoPage.addTodo("Buy milk");
        todoPage.addTodo("Write Playwright tests");

        // Verify count
        Assert.assertEquals(todoPage.getTodoCount(), 2, "Todo count should be 2");

        // Mark first completed
        todoPage.completeTodo("Buy milk");

        // Verify completion
        Assert.assertTrue(todoPage.isTodoCompleted("Buy milk"), "Buy milk should be completed");
        Assert.assertFalse(todoPage.isTodoCompleted("Write Playwright tests"), "Write Playwright tests should not be completed");
    }
}
