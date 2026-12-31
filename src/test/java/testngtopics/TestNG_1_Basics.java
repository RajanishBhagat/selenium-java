package testngtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;

/*
   - TestNG Basics for Selenium
   - TestNG is a testing framework inspired by JUnit and NUnit.
   - It provides powerful annotations, grouping, ordering and reporting.

   - TestNG Annotation execution order:
        @BeforeSuite → @BeforeClass → @BeforeMethod → @Test
                                   → @AfterMethod  → @AfterClass → @AfterSuite

   - Key annotations:
        Annotation              Runs
        @BeforeSuite            Once before all tests in the suite
        @AfterSuite             Once after all tests in the suite
        @BeforeClass            Once before first test in the class
        @AfterClass             Once after last test in the class
        @BeforeMethod           Before EACH @Test method
        @AfterMethod            After EACH @Test method (alwaysRun=true for cleanup)
        @Test                   Marks a test method
        @Test(priority=N)       Run order (lower = first; default = 0)
        @Test(groups="smoke")   Group tag for selective running
        @Test(enabled=false)    Skip this test
        @Test(description="")   Human-readable description

   - Assert methods:
        Assert.assertEquals(actual, expected)      Passes if actual == expected
        Assert.assertTrue(condition)               Passes if condition is true
        Assert.assertFalse(condition)              Passes if condition is false
        Assert.assertNotNull(object)               Passes if object is not null
        Assert.assertNull(object)                  Passes if object is null
        Assert.assertNotEquals(a, b)               Passes if a != b
        Assert.fail("message")                     Explicitly fails the test

   - Interview Questions:
        Q: What is the difference between @BeforeMethod and @BeforeClass?
        A: @BeforeMethod runs before EACH test method.
           @BeforeClass runs once before the FIRST test method in the class.

        Q: What does alwaysRun=true do in @AfterMethod?
        A: Ensures teardown always runs even if the test throws an exception.

        Q: What is the TestNG test execution order?
        A: BeforeSuite > BeforeTest > BeforeClass > BeforeMethod
           > @Test > AfterMethod > AfterClass > AfterTest > AfterSuite

        Q: How do you skip a test in TestNG?
        A: Set @Test(enabled=false) on the test method.

        Q: What is Assert.fail()?
        A: It immediately fails the current test with the given message.
 */
public class TestNG_1_Basics {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Lifecycle hooks ───────────────────────────────────────────

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("@BeforeSuite  : Suite starting...");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("@BeforeClass  : Class starting — creating WebDriver...");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox");
        driver = new ChromeDriver(options);
        wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        System.out.println("@BeforeClass  : WebDriver created.");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("@BeforeMethod : Navigating to home page...");
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        System.out.println("@AfterMethod  : Test completed.");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        System.out.println("@AfterClass   : Quitting WebDriver...");
        if (driver != null) driver.quit();
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("@AfterSuite   : Suite finished.");
    }

    // ── Test methods ──────────────────────────────────────────────

    @Test(priority = 1,
          groups = {"smoke"},
          description = "Verify the home page title is correct")
    public void verifyHomePageTitle() {
        System.out.println("  [TEST] verifyHomePageTitle");
        String title = driver.getTitle();
        System.out.println("  Title: " + title);
        Assert.assertEquals(title, "The Internet", "Home page title mismatch");
    }

    @Test(priority = 2,
          groups = {"smoke", "login"},
          description = "Valid login should redirect to secure area")
    public void validLoginTest() {
        System.out.println("  [TEST] validLoginTest");
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();

        wait.until(ExpectedConditions.urlContains("/secure"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/secure"),
            "Should redirect to /secure after valid login");

        String flashMsg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(flashMsg.contains("You logged into a secure area!"),
            "Flash message should confirm login");

        System.out.println("  Login passed. URL: " + currentUrl);
    }

    @Test(priority = 3,
          groups = {"regression", "login"},
          description = "Invalid login should show error message")
    public void invalidLoginTest() {
        System.out.println("  [TEST] invalidLoginTest");
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("wronguser");
        driver.findElement(By.id("password")).sendKeys("wrongpassword");
        driver.findElement(By.cssSelector("button.radius")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        String errorMsg = driver.findElement(By.id("flash")).getText();

        Assert.assertFalse(driver.getCurrentUrl().contains("/secure"),
            "Should NOT redirect to /secure with invalid credentials");
        Assert.assertTrue(errorMsg.contains("Your username is invalid!"),
            "Error message should indicate invalid credentials");

        System.out.println("  Error message: " + errorMsg.trim());
    }

    @Test(priority = 4,
          groups = {"smoke"},
          description = "Verify login page elements are present")
    public void loginPageElementsTest() {
        System.out.println("  [TEST] loginPageElementsTest");
        driver.get("https://the-internet.herokuapp.com/login");

        Assert.assertNotNull(driver.findElement(By.id("username")),
            "Username field should exist");
        Assert.assertNotNull(driver.findElement(By.id("password")),
            "Password field should exist");
        Assert.assertNotNull(driver.findElement(By.cssSelector("button.radius")),
            "Login button should exist");

        Assert.assertTrue(driver.findElement(By.id("username")).isDisplayed(),
            "Username field should be visible");
        Assert.assertTrue(driver.findElement(By.id("username")).isEnabled(),
            "Username field should be enabled");

        System.out.println("  All elements present and visible.");
    }

    @Test(priority = 5,
          enabled = false,
          description = "This test is disabled — will be skipped")
    public void disabledTest() {
        System.out.println("  [TEST] This should never run");
        Assert.fail("This test should have been skipped");
    }
}
