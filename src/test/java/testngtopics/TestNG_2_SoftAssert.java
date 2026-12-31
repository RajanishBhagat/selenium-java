package testngtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/*
   - SoftAssert in TestNG
   - By default, TestNG's Assert class (HardAssert) STOPS the test immediately
     when an assertion fails — subsequent assertions are never executed.
   - SoftAssert COLLECTS all assertion failures and reports them ALL at the end
     when you call softAssert.assertAll().

   - Hard Assert (default):
        Assert.assertEquals(actual, expected);   ← Test STOPS here if it fails
        Assert.assertTrue(condition);            ← This line never reached if above fails

   - Soft Assert:
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(actual, expected);     ← Failure recorded, test continues
        soft.assertTrue(condition);              ← This line always executes
        soft.assertAll();                        ← Reports ALL collected failures at once

   - Important rules:
        1. Create a NEW SoftAssert instance per @Test method (never static/shared).
        2. ALWAYS call soft.assertAll() at the end — without it the test always passes.
        3. SoftAssert is from org.testng.asserts.SoftAssert (not standard Assert).

   - When to use Soft Assert:
        - Validating multiple fields on a form/page in one test.
        - UI verification where you want to see ALL broken elements, not just the first.

   - Interview Questions:
        Q: What is the difference between Assert and SoftAssert?
        A: Assert (HardAssert) stops the test on first failure.
           SoftAssert collects all failures and reports them when assertAll() is called.

        Q: What happens if you forget assertAll()?
        A: The test PASSES even if assertions failed — SoftAssert silently discards them.

        Q: Can you use one SoftAssert instance across multiple tests?
        A: No. Create a new SoftAssert per @Test to avoid one test's failures affecting another.
 */
public class TestNG_2_SoftAssert {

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
    //  Hard Assert — test stops at first failure
    // ══════════════════════════════════════════════════════════
    @Test(description = "Hard Assert demo — stops on first failure")
    public void hardAssertDemo() {

        driver.get("https://the-internet.herokuapp.com/login");

        String title = driver.getTitle();
        System.out.println("[HardAssert] Testing login page elements...");

        // This passes
        Assert.assertEquals(title, "The Internet", "Title mismatch");
        System.out.println("[HardAssert] Title OK");

        // This passes
        Assert.assertTrue(driver.findElement(By.id("username")).isDisplayed(),
            "Username not visible");
        System.out.println("[HardAssert] Username visible OK");

        // This passes
        Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed(),
            "Password not visible");
        System.out.println("[HardAssert] Password visible OK");

        System.out.println("[HardAssert] All checks passed.");
    }

    // ══════════════════════════════════════════════════════════
    //  Soft Assert — collects ALL failures, then reports at end
    // ══════════════════════════════════════════════════════════
    @Test(description = "Soft Assert demo — collects all failures before reporting")
    public void softAssertDemo() {

        // ALWAYS create a new SoftAssert per test method
        SoftAssert soft = new SoftAssert();

        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("[SoftAssert] Testing login page elements...");

        // 1. Title check
        String title = driver.getTitle();
        soft.assertEquals(title, "The Internet", "Title mismatch");
        System.out.println("[SoftAssert] 1. Title checked: " + title);

        // 2. Heading check
        String heading = driver.findElement(By.tagName("h2")).getText();
        soft.assertEquals(heading, "Login Page", "Heading mismatch");
        System.out.println("[SoftAssert] 2. Heading checked: " + heading);

        // 3. Username field visible
        soft.assertTrue(driver.findElement(By.id("username")).isDisplayed(),
            "Username field not visible");
        System.out.println("[SoftAssert] 3. Username visible checked");

        // 4. Password field visible
        soft.assertTrue(driver.findElement(By.id("password")).isDisplayed(),
            "Password field not visible");
        System.out.println("[SoftAssert] 4. Password visible checked");

        // 5. Username field enabled
        soft.assertTrue(driver.findElement(By.id("username")).isEnabled(),
            "Username not enabled");
        System.out.println("[SoftAssert] 5. Username enabled checked");

        // 6. Login button text
        String btnText = driver.findElement(By.cssSelector("button.radius")).getText();
        soft.assertEquals(btnText, "Login", "Button text mismatch");
        System.out.println("[SoftAssert] 6. Button text checked: " + btnText);

        // 7. URL check
        soft.assertTrue(driver.getCurrentUrl().contains("login"),
            "URL should contain 'login'");
        System.out.println("[SoftAssert] 7. URL checked");

        System.out.println("[SoftAssert] All soft assertions collected. Calling assertAll()...");

        // MUST call assertAll() — reports all collected failures at once
        soft.assertAll();
    }

    // ══════════════════════════════════════════════════════════
    //  Soft Assert after action — verify login result
    // ══════════════════════════════════════════════════════════
    @Test(description = "Soft Assert after login — verify secure area page")
    public void softAssertAfterLogin() {

        SoftAssert soft = new SoftAssert();

        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();

        System.out.println("[SoftAssert] Verifying secure area after login...");

        // Verify multiple things about the secure page
        soft.assertTrue(driver.getCurrentUrl().contains("/secure"),
            "URL should contain /secure");

        soft.assertEquals(driver.getTitle(), "The Internet",
            "Page title mismatch");

        String flash = driver.findElement(By.id("flash")).getText();
        soft.assertTrue(flash.contains("You logged into a secure area!"),
            "Flash message should confirm login");

        soft.assertTrue(driver.findElement(By.cssSelector("a.button")).isDisplayed(),
            "Logout button should be visible");

        soft.assertNotNull(driver.findElement(By.tagName("h2")).getText(),
            "Heading should not be null");

        System.out.println("[SoftAssert] Flash: " + flash.trim());
        System.out.println("[SoftAssert] URL  : " + driver.getCurrentUrl());

        // Reports all failures at once — if any
        soft.assertAll();
        System.out.println("[SoftAssert] All checks passed.");
    }
}
