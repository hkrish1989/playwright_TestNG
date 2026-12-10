# Playwright TestNG Automation Framework

## Folder Structure
- `src/main/java/driver`: Base class and Driver management.
- `src/main/java/pages`: Page Objects (POM).
- `src/main/java/report`: Extent reporting configuration.
- `src/test/java/tests`: Test scripts using TestNG.
- `src/test/java/listeners`: Retry logic and result logging.

## Page Object Model (POM)
- **Pattern**: Standard Page Object Model (Playwright Locators).
- **Initialization**: Locators are declared using `page.locator(selector)`.
- **Constructor**: Accepts a Playwright `Page` instance for thread safety.
- **Methods**: Encapsulates actions like `login()` and `navigateTo()`.

## TestNG Usage
- **@BeforeMethod**: Calls `baseTest.setUp()` for fresh browser context.
- **@AfterMethod**: Calls `baseTest.tearDown()` to release resources.
- **@Test**: Marks methods as executable test cases.
- **Listeners**: Handles retries and suite metrics (defined in `testng.xml`).

## Execution
Execute tests via `testng.xml` or `mvn test`.
		