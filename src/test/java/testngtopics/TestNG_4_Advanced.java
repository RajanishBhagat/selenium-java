package testngtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
//import org.testng.annotations.annotation.ITestAnnotation;


/*
   - TestNG Advanced Features
   - This file covers the advanced TestNG features not shown in Selenium_34:
        1. @Test(dependsOnMethods)   — run after another test, skip if dependency fails
        2. @Test(invocationCount)    — repeat a test N times
        3. @Test(timeOut)            — fail test if it exceeds the given milliseconds
        4. @Parameters + @Optional   — receive values from testng.xml with defaults
        5. ITestListener             — hook into test events (start/pass/fail/skip)
        6. IRetryAnalyzer            — automatically retry flaky tests
        7. IAnnotationTransformer    — apply retry globally without touching each @Test

   ─── @Test(dependsOnMethods) ──────────────────────────────────────────────────
   - Declares that this test must run AFTER another method succeeds.
   - If the dependency fails, this test is SKIPPED (not failed).
   - Use sparingly — independent tests are easier to parallelise and debug.

   ─── @Test(invocationCount) ──────────────────────────────────────────────────
   - Runs the test method N times in sequence.
   - Useful for stability checks (e.g. "run 5 times, all must pass").

   ─── @Test(timeOut) ──────────────────────────────────────────────────────────
   - Fails the test if it takes longer than the specified milliseconds.
   - Value is in milliseconds: timeOut = 10000 means 10 seconds.

   ─── @Parameters + @Optional ─────────────────────────────────────────────────
   - @Parameters reads values from the <parameter> tags in testng.xml.
   - @Optional provides a fallback if the parameter is absent from XML.

   ─── ITestListener ───────────────────────────────────────────────────────────
   - Interface for reacting to test lifecycle events.
   - Methods: onTestStart, onTestSuccess, onTestFailure, onTestSkipped, onFinish.
   - Commonly used for screenshot-on-failure and console logging.

   ─── IRetryAnalyzer ──────────────────────────────────────────────────────────
   - Interface for retrying failed tests automatically.
   - Implement retry(ITestResult) — return true to retry, false to stop.

   ─── IAnnotationTransformer ──────────────────────────────────────────────────
   - Modifies TestNG annotations at runtime.
   - Used to apply IRetryAnalyzer to ALL tests without editing each @Test.

   - Interview Questions:
        Q: What is dependsOnMethods in TestNG?
        A: It declares that a test depends on another method. If the dependency
           fails, this test is SKIPPED, not run.

        Q: What is ITestListener?
        A: An interface to hook into test events. Implement onTestFailure()
           to capture screenshots, log errors, or send notifications.

        Q: What is IRetryAnalyzer?
        A: An interface for automatic retry of failed tests.
           retry(result) returns true to run again, false to stop retrying.

        Q: What is IAnnotationTransformer?
        A: Modifies annotations at runtime. Used to set retryAnalyzer
           on every @Test method without changing each annotation individually.

        Q: What does @Test(timeOut=10000) do?
        A: The test fails with TestTimeoutException if it runs longer than 10 seconds.
 */
public class TestNG_4_Advanced {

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
    //  1. @Test(dependsOnMethods)
    // ══════════════════════════════════════════════════════════

    @Test(priority = 1,
          description = "Login — dependency for subsequent tests")
    public void loginTest() {
        System.out.println("  [loginTest] Running...");
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("/secure"));
        System.out.println("  [loginTest] PASSED");
    }

    @Test(priority = 2,
          dependsOnMethods = {"loginTest"},
          description = "Verify secure area — only runs if loginTest passes")
    public void verifySecureArea() {
        System.out.println("  [verifySecureArea] Running (depends on loginTest)...");
        // This test runs only if loginTest() passed
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();
        String heading = driver.findElement(By.tagName("h2")).getText();
        Assert.assertEquals(heading, "Secure Area");
        System.out.println("  [verifySecureArea] PASSED — heading: " + heading);
    }

    @Test(priority = 3,
          dependsOnMethods = {"verifySecureArea"},
          description = "Logout — depends on verifySecureArea")
    public void logoutTest() {
        System.out.println("  [logoutTest] Running (depends on verifySecureArea)...");
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();
        driver.findElement(By.cssSelector("a.button")).click();
        Assert.assertTrue(driver.findElement(By.id("flash")).getText().contains("You logged out"));
        System.out.println("  [logoutTest] PASSED");
    }

    // ══════════════════════════════════════════════════════════
    //  2. @Test(invocationCount) — run the test N times
    // ══════════════════════════════════════════════════════════

    private int invocationCounter = 0;

    @Test(priority = 4,
          invocationCount = 3,
          description = "Run this test 3 times to check stability")
    public void stabilityTest() {
        invocationCounter++;
        System.out.println("  [stabilityTest] Invocation #" + invocationCounter);
        driver.get("https://the-internet.herokuapp.com/");
        Assert.assertEquals(driver.getTitle(), "The Internet",
            "Title mismatch on invocation " + invocationCounter);
        System.out.println("  [stabilityTest] Invocation #" + invocationCounter + " PASSED");
    }

    // ══════════════════════════════════════════════════════════
    //  3. @Test(timeOut) — fail if test exceeds time limit
    // ══════════════════════════════════════════════════════════

    @Test(priority = 5,
          timeOut = 15000,         // 15 seconds — test must complete within this time
          description = "Test must complete within 15 seconds")
    public void timedTest() throws InterruptedException {
        System.out.println("  [timedTest] Running with 15s timeout...");
        driver.get("https://the-internet.herokuapp.com/login");
        // Simulate a task that takes 1 second — well within the 15s limit
        Thread.sleep(1000);
        Assert.assertEquals(driver.getTitle(), "The Internet");
        System.out.println("  [timedTest] Completed within timeout. PASSED");
    }

    // ══════════════════════════════════════════════════════════
    //  4. @Parameters + @Optional
    //     Parameters come from testng.xml:
    //     <parameter name="browser" value="chrome"/>
    //     <parameter name="baseUrl" value="https://the-internet.herokuapp.com"/>
    // ══════════════════════════════════════════════════════════

    @Test(priority = 6,
          description = "Test using @Parameters from testng.xml with @Optional fallback")
    @Parameters({"browser", "baseUrl"})
    public void parameterTest(
            @Optional("chrome")                                    String browser,
            @Optional("https://the-internet.herokuapp.com") String baseUrl) {

        System.out.println("  [parameterTest] browser=" + browser + " baseUrl=" + baseUrl);
        // Uses provided values or @Optional defaults if not in XML
        driver.get(baseUrl);
        Assert.assertEquals(driver.getTitle(), "The Internet",
            "Title mismatch for baseUrl=" + baseUrl);
        System.out.println("  [parameterTest] PASSED");
    }

    // ══════════════════════════════════════════════════════════
    //  5. ITestListener — screenshot on failure
    //     Register in testng.xml:
    //     <listeners><listener class-name="testngtopics.Selenium_43_TestNG_Advanced$ScreenshotListener"/></listeners>
    //     Or on the class: @Listeners(Selenium_43_TestNG_Advanced.ScreenshotListener.class)
    // ══════════════════════════════════════════════════════════

    public static class ScreenshotListener implements ITestListener {

        @Override
        public void onTestStart(ITestResult result) {
            System.out.println("  [Listener] START  : " + result.getMethod().getMethodName());
        }

        @Override
        public void onTestSuccess(ITestResult result) {
            System.out.println("  [Listener] PASS   : " + result.getMethod().getMethodName());
        }

        @Override
        public void onTestFailure(ITestResult result) {
            System.out.println("  [Listener] FAIL   : " + result.getMethod().getMethodName());
            System.out.println("  [Listener] Reason : " + result.getThrowable().getMessage());

            // Capture screenshot on failure
            // Note: To get the driver here, use a ThreadLocal or DriverManager
            // Example (requires DriverManager.getDriver()):
            // WebDriver driver = DriverManager.getDriver();
            // if (driver instanceof TakesScreenshot) {
            //     byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
            //     try {
            //         Files.write(Path.of("screenshots", result.getName() + ".png"), screenshot);
            //     } catch (Exception e) { e.printStackTrace(); }
            // }
        }

        @Override
        public void onTestSkipped(ITestResult result) {
            System.out.println("  [Listener] SKIP   : " + result.getMethod().getMethodName());
        }
    }

    // ══════════════════════════════════════════════════════════
    //  6. IRetryAnalyzer — retry flaky tests up to N times
    //     Usage: @Test(retryAnalyzer = RetryAnalyzer.class)
    // ══════════════════════════════════════════════════════════

    public static class RetryAnalyzer implements IRetryAnalyzer {
        private int attempt   = 0;
        private static final int MAX_RETRY = 2;   // retry up to 2 times

        @Override
        public boolean retry(ITestResult result) {
            if (attempt < MAX_RETRY) {
                attempt++;
                System.out.println("  [RetryAnalyzer] Retrying '"
                    + result.getMethod().getMethodName()
                    + "' — attempt " + attempt + " of " + MAX_RETRY);
                return true;    // true = retry
            }
            return false;       // false = stop retrying, mark as FAILED
        }
    }

    private int flakyCounter = 0;

    @Test(priority = 7,
          retryAnalyzer = RetryAnalyzer.class,
          description = "Simulates a flaky test that fails on first run then passes")
    public void flakyTest() {
        flakyCounter++;
        System.out.println("  [flakyTest] attempt #" + flakyCounter);
        // Fail on first attempt, pass on retry
        if (flakyCounter < 2) {
            Assert.fail("Simulated flaky failure on attempt " + flakyCounter);
        }
        driver.get("https://the-internet.herokuapp.com/");
        Assert.assertEquals(driver.getTitle(), "The Internet");
        System.out.println("  [flakyTest] PASSED on attempt #" + flakyCounter);
    }

    // ══════════════════════════════════════════════════════════
    //  7. IAnnotationTransformer — apply RetryAnalyzer to ALL tests globally
    //     Register in testng.xml:
    //     <listeners>
    //       <listener class-name="testngtopics.Selenium_43_TestNG_Advanced$GlobalRetryTransformer"/>
    //     </listeners>
    // ══════════════════════════════════════════════════════════

    public static class GlobalRetryTransformer implements IAnnotationTransformer {
//
//        @Override
//        public void transform(ITestAnnotation annotation,
//                              Class          testClass,
//                              Constructor    testConstructor,
//                              Method         testMethod) {
//            // Apply RetryAnalyzer to every @Test method automatically
//            annotation.setRetryAnalyzer(RetryAnalyzer.class);
//        }
    }
}
