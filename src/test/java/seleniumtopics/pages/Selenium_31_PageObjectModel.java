package seleniumtopics.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*
   - Page Object Model (POM) in Selenium
   - POM is a design pattern that encapsulates page locators and page actions
     inside dedicated Page classes, keeping them separate from test assertions.
   - Tests only call page methods — they never use raw By.* locators directly.

   - Benefits:
        1. Reusability — same page object used across multiple tests
        2. Maintainability — locator changes in one place only
        3. Readability — test reads like a business scenario
        4. Separation of concerns — test logic vs page interaction

   - Two POM styles:
        A) Manual POM (By fields)         — locators as final By fields in page class
        B) PageFactory (@FindBy)          — locators as annotated WebElement fields

   ─── Style A: Manual POM (By fields) ─────────────────────────────────────────
   - Locators stored as private final By fields
   - Methods return the next page object (fluent pattern)
   - Works seamlessly with explicit waits

   ─── Style B: PageFactory (@FindBy) ───────────────────────────────────────────
   - Fields annotated with @FindBy and initialised by PageFactory.initElements()
   - Elements looked up lazily on each access (avoids stale element)
   - Less compatible with explicit waits (use carefully)

   - Interview Questions:
        Q: What is the Page Object Model?
        A: A design pattern where each web page is represented by a class.
           Locators and page interactions are defined in the page class.
           Tests call page methods and assert against return values.

        Q: What is PageFactory?
        A: PageFactory.initElements(driver, this) initialises @FindBy-annotated
           fields as lazy proxies — the element is looked up each time it is used.

        Q: What is the difference between By fields and @FindBy?
        A: By fields work naturally with explicit waits.
           @FindBy uses lazy proxies managed by PageFactory — simpler to write
           but harder to combine with WebDriverWait.

        Q: What is the fluent page return pattern?
        A: Page methods return the next expected page object.
           e.g. loginPage.login("user","pass") returns a SecureAreaPage.
           This allows chained calls: new LoginPage(d).open().login(u,p).isLoaded()
 */
public class Selenium_31_PageObjectModel {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox");
        driver = new ChromeDriver(options);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    // ══════════════════════════════════════════════════════════
    //  Style A — Manual POM using By fields (pages package)
    // ══════════════════════════════════════════════════════════

    @Test(description = "POM Style A: Valid login using By-field page objects")
    public void validLoginWithPOM() {
        LoginPage loginPage = new LoginPage(driver);

        // Open the page
        loginPage.open();
        Assert.assertEquals(loginPage.getHeading(), "Login Page");

        // Perform login
        loginPage.login("tomsmith", "SuperSecretPassword!");

        // Verify secure area
        SecureAreaPage securePage = new SecureAreaPage(driver);
        Assert.assertTrue(securePage.isLoaded(),
            "Should be on secure area after login");
        Assert.assertTrue(securePage.getFlashMessage().contains("You logged into a secure area!"),
            "Flash message should confirm login");
        Assert.assertTrue(securePage.isLogoutButtonVisible(),
            "Logout button should be visible");

        System.out.println("POM A login test PASSED");
        System.out.println("  Secure heading: " + securePage.getHeading());
        System.out.println("  Flash message : " + securePage.getFlashMessage().trim());
    }

    @Test(description = "POM Style A: Invalid login shows error")
    public void invalidLoginWithPOM() {
        LoginPage loginPage = new LoginPage(driver).open();

        loginPage.login("wronguser", "wrongpass");

        String flash = loginPage.getFlashMessage();
        Assert.assertTrue(flash.contains("Your username is invalid!"),
            "Error message should appear for invalid login");
        Assert.assertFalse(loginPage.getCurrentUrl().contains("/secure"),
            "Should not reach secure page");

        System.out.println("POM A invalid login test PASSED");
        System.out.println("  Error: " + flash.trim());
    }

    @Test(description = "POM Style A: Login and logout flow")
    public void loginAndLogoutWithPOM() {
        LoginPage loginPage     = new LoginPage(driver).open();
        SecureAreaPage secure   = new SecureAreaPage(driver);

        loginPage.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(secure.isLoaded());

        LoginPage afterLogout = secure.logout();
        Assert.assertTrue(afterLogout.getFlashMessage().contains("You logged out"),
            "Flash should confirm logout");

        System.out.println("POM A login-logout flow PASSED");
    }

    // ══════════════════════════════════════════════════════════
    //  Style B — PageFactory using @FindBy annotations
    // ══════════════════════════════════════════════════════════

    /**
     * Inline PageFactory-based page object — defined here as an inner class
     * to demonstrate the @FindBy pattern alongside the test.
     */
    static class LoginPageFactory {

        @FindBy(id = "username")
        private WebElement usernameField;

        @FindBy(id = "password")
        private WebElement passwordField;

        @FindBy(css = "button.radius")
        private WebElement loginButton;

        @FindBy(id = "flash")
        private WebElement flashMsg;

        @FindBy(tagName = "h2")
        private WebElement heading;

        public LoginPageFactory(WebDriver driver) {
            // Initialises all @FindBy fields as lazy proxies
            PageFactory.initElements(driver, this);
        }

        public void open(WebDriver driver) {
            driver.get("https://the-internet.herokuapp.com/login");
        }

        public void login(String username, String password) {
            usernameField.clear();
            usernameField.sendKeys(username);
            passwordField.clear();
            passwordField.sendKeys(password);
            loginButton.click();
        }

        public String getFlash()   { return flashMsg.getText(); }
        public String getHeading() { return heading.getText(); }
    }

    @Test(description = "POM Style B: Valid login using PageFactory @FindBy")
    public void validLoginWithPageFactory() {
        LoginPageFactory page = new LoginPageFactory(driver);
        page.open(driver);

        Assert.assertEquals(page.getHeading(), "Login Page");

        page.login("tomsmith", "SuperSecretPassword!");

        Assert.assertTrue(driver.getCurrentUrl().contains("/secure"),
            "Should reach /secure after valid login");
        Assert.assertTrue(page.getFlash().contains("You logged into"),
            "Flash should confirm login");

        System.out.println("PageFactory login test PASSED");
        System.out.println("  URL   : " + driver.getCurrentUrl());
        System.out.println("  Flash : " + page.getFlash().trim());
    }
}
