package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/*
   - ThreadLocal<WebDriver> for Parallel Test Execution
   - In parallel testing each thread must have its OWN WebDriver instance.
   - Sharing a single driver across threads causes race conditions and failures.
   - ThreadLocal<T> stores a separate value per thread — perfect for WebDriver.

   - How ThreadLocal works:
        ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
        DRIVER.set(new ChromeDriver());     // stores driver for THIS thread
        DRIVER.get();                       // retrieves driver for THIS thread
        DRIVER.remove();                    // clears driver for THIS thread

   - DriverManager pattern:
        A static utility class (DriverManager) holds a ThreadLocal<WebDriver>.
        @BeforeMethod creates a new driver and stores it.
        @AfterMethod quits the driver and removes it from the ThreadLocal.
        Test methods call DriverManager.getDriver() to get their thread's driver.

   - To run tests in parallel with TestNG, set testng.xml:
        <suite name="Parallel" parallel="methods" thread-count="3">

   - Interview Questions:
        Q: Why use ThreadLocal<WebDriver> for parallel testing?
        A: Parallel tests run in multiple threads. Without ThreadLocal, they would
           share a single WebDriver instance causing race conditions.
           ThreadLocal stores a separate driver per thread.

        Q: What is the difference between parallel="methods" and parallel="tests"?
        A: parallel="methods" runs @Test methods in parallel within the same <test>.
           parallel="tests" runs the <test> blocks in parallel.

        Q: What happens if you don't call ThreadLocal.remove() in @AfterMethod?
        A: The thread's driver reference leaks into the thread pool.
           On re-use the thread gets the old stale driver reference.
           Always call DRIVER.remove() after quitting.

        Q: Can you use static WebDriver fields for parallel testing?
        A: No. Static fields are shared across all instances.
           Use ThreadLocal to give each thread its own driver.
 */
public class Selenium_23_ThreadLocal {

    // ── DriverManager — inner static class ───────────────────────
    static final class DriverManager {

        private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

        private DriverManager() { }

        public static void create(boolean headless) {
            ChromeOptions opts = new ChromeOptions();
            if (headless) opts.addArguments("--headless=new");
            opts.addArguments("--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage");
            DRIVER.set(new ChromeDriver(opts));
        }

        public static WebDriver getDriver() {
            return DRIVER.get();
        }

        public static void quit() {
            WebDriver d = DRIVER.get();
            if (d != null) {
                d.quit();
                DRIVER.remove();    // prevent driver leak across pooled threads
            }
        }
    }

    // ── Lifecycle hooks ───────────────────────────────────────────

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.create(true);
        System.out.println("  [" + Thread.currentThread().getName() + "] Driver created");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("  [" + Thread.currentThread().getName() + "] Driver quitting");
        DriverManager.quit();
    }

    // ── DataProvider for parallel demonstration ───────────────────
    @DataProvider(name = "pages", parallel = true)
    public Object[][] pages() {
        return new Object[][] {
            { "https://the-internet.herokuapp.com/login",       "The Internet" },
            { "https://the-internet.herokuapp.com/checkboxes",  "The Internet" },
            { "https://the-internet.herokuapp.com/dropdown",    "The Internet" }
        };
    }

    // ── Test methods — each runs in its own thread ────────────────

    @Test(description = "Verify login page loads")
    public void loginPageTest() {
        WebDriver driver = DriverManager.getDriver();
        driver.get("https://the-internet.herokuapp.com/login");

        String title = driver.getTitle();
        System.out.println("  [" + Thread.currentThread().getName() + "] loginPageTest → " + title);
        Assert.assertEquals(title, "The Internet");

        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("/secure"),
            "Should land on /secure");
        System.out.println("  [" + Thread.currentThread().getName() + "] Login PASSED");
    }

    @Test(description = "Verify checkboxes page loads")
    public void checkboxesPageTest() {
        WebDriver driver = DriverManager.getDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        String title = driver.getTitle();
        System.out.println("  [" + Thread.currentThread().getName() + "] checkboxesPageTest → " + title);
        Assert.assertEquals(title, "The Internet");

        java.util.List<org.openqa.selenium.WebElement> boxes =
            driver.findElements(By.cssSelector("input[type='checkbox']"));
        Assert.assertEquals(boxes.size(), 2, "Should have 2 checkboxes");
        System.out.println("  [" + Thread.currentThread().getName() + "] Checkboxes PASSED");
    }

    @Test(description = "Verify dropdown page loads")
    public void dropdownPageTest() {
        WebDriver driver = DriverManager.getDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");

        String title = driver.getTitle();
        System.out.println("  [" + Thread.currentThread().getName() + "] dropdownPageTest → " + title);
        Assert.assertEquals(title, "The Internet");

        new org.openqa.selenium.support.ui.Select(
            driver.findElement(By.id("dropdown"))
        ).selectByVisibleText("Option 1");

        Assert.assertEquals(
            new org.openqa.selenium.support.ui.Select(
                driver.findElement(By.id("dropdown"))
            ).getFirstSelectedOption().getText(),
            "Option 1"
        );
        System.out.println("  [" + Thread.currentThread().getName() + "] Dropdown PASSED");
    }

    // Data-driven parallel test using DataProvider
    @Test(dataProvider = "pages",
          description  = "Data-driven page title check — runs each row in a separate thread")
    public void parallelPageTitleTest(String url, String expectedTitle) {
        WebDriver driver = DriverManager.getDriver();
        driver.get(url);

        String title = driver.getTitle();
        System.out.printf("  [%s] URL: %s → title: %s%n",
            Thread.currentThread().getName(), url, title);

        Assert.assertEquals(title, expectedTitle,
            "Title mismatch for " + url);
    }
}
