package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import driver.BaseTest;

public class TodoPage {
    private Page page;
    private BaseTest baseTest = new BaseTest();

    // Locators
    private Locator newTodoInput;
    private Locator todoItems;
    private Locator todoCount;

    public TodoPage(Page page) {
        this.page = page;
        this.newTodoInput = page.locator("input.new-todo");
        this.todoItems = page.locator("ul.todo-list li");
        this.todoCount = page.locator("span.todo-count");
    }

    public void navigateTo() {
        page.navigate("https://demo.playwright.dev/todomvc/");
    }

    public void addTodo(String task) {
        newTodoInput.fill(task);
        newTodoInput.press("Enter");
    }

    public void completeTodo(String task) {
        page.locator("li:has-text(\"" + task + "\") .toggle").click();
    }

    public int getTodoCount() {
        return todoItems.count();
    }

    public boolean isTodoCompleted(String task) {
        return page.locator("li:has-text(\"" + task + "\")").getAttribute("class").contains("completed");
    }
}
