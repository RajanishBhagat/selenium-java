package seleniumtopics;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/*
   - WebDriver Timeouts + PageLoadStrategy + document.readyState
   - WebDriver exposes three timeout settings via driver.manage().timeouts():
        1. pageLoadTimeout  — max time to wait for driver.get() / navigate() to complete
        2. scriptTimeout    — max time to wait for executeAsyncScript() callback
        3. implicitlyWait   — global element-search timeout

   - PageLoadStrategy controls WHEN driver.get() returns:
        NORMAL   — waits for the full load event (all resources loaded)
        EAGER    — returns after DOMContentLoaded (HTML parsed, before images/scripts)
        NONE     — returns immediately after sending the navigation command

   ─── WebDriver Timeouts ───────────────────────────────────────────────────────
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

   ─── PageLoadStrategy ─────────────────────────────────────────────────────────
        Strategy    WebDriver.get() waits until...        Best for
        NORMAL      Full load event                        Default; most pages
        EAGER       DOMContentLoaded event                 Pages with slow resources
        NONE        No wait (returns immediately)          SPAs / custom navigation

   - Interview Questions:
        Q: What is pageLoadTimeout?
        A: Sets how long driver.get() waits for the page load event before
           throwing TimeoutException. Default is 300 seconds.

        Q: What is scriptTimeout?
        A: Sets how long executeAsyncScript() waits for the callback to be called
           before throwing ScriptTimeoutException.

        Q: What is PageLoadStrategy.EAGER?
        A: Returns control after DOMContentLoaded (HTML is parsed, DOM is ready)
           without waiting for all images, stylesheets and scripts to load.

        Q: How do you check if a page has fully loaded?
        A: Use document.readyState via JavascriptExecutor:
           js.executeScript("return document.readyState") returns "complete" when done.
 */
public class Selenium_5_WaitTimeoutsAndPageLoad {

    public static void main(String[] args) throws Exception {

        // ══════════════════════════════════════════════════════════
        //  1. pageLoadTimeout — wait limit for driver.get()
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. pageLoadTimeout ===\n");

        ChromeOptions opts1 = new ChromeOptions();
        opts1.addArguments("--headless=new", "--no-sandbox");
        WebDriver driver1 = new ChromeDriver(opts1);

        // Set page-load timeout to 30 seconds (default is 300s)
        driver1.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        System.out.println("pageLoadTimeout set: 30 seconds");

        driver1.get("https://the-internet.herokuapp.com/");
        System.out.println("Title: " + driver1.getTitle());
        driver1.quit();

        // ══════════════════════════════════════════════════════════
        //  2. scriptTimeout — wait limit for executeAsyncScript()
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. scriptTimeout ===\n");

        ChromeOptions opts2 = new ChromeOptions();
        opts2.addArguments("--headless=new", "--no-sandbox");
        WebDriver driver2 = new ChromeDriver(opts2);

        // Set script timeout to 10 seconds (default is 30s)
        driver2.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
        System.out.println("scriptTimeout set: 10 seconds");

        driver2.get("https://the-internet.herokuapp.com/");

        // executeAsyncScript waits up to scriptTimeout for the callback
        Object asyncResult = ((JavascriptExecutor) driver2).executeAsyncScript("""
            const callback = arguments[arguments.length - 1];
            setTimeout(() => callback('async result after 500ms'), 500);
        """);
        System.out.println("Async script result: " + asyncResult);
        driver2.quit();

        // ══════════════════════════════════════════════════════════
        //  3. PageLoadStrategy.NORMAL (default)
        //     Waits for the full load event
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 3. PageLoadStrategy.NORMAL ===\n");

        ChromeOptions normalOpts = new ChromeOptions();
        normalOpts.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        normalOpts.addArguments("--headless=new", "--no-sandbox");
        WebDriver normalDriver = new ChromeDriver(normalOpts);

        long start = System.currentTimeMillis();
        normalDriver.get("https://the-internet.herokuapp.com/");
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("NORMAL  — loaded in " + elapsed + "ms, readyState: "
            + ((JavascriptExecutor) normalDriver).executeScript("return document.readyState"));
        normalDriver.quit();

        // ══════════════════════════════════════════════════════════
        //  4. PageLoadStrategy.EAGER
        //     Returns after DOMContentLoaded (before images/scripts finish)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 4. PageLoadStrategy.EAGER ===\n");

        ChromeOptions eagerOpts = new ChromeOptions();
        eagerOpts.setPageLoadStrategy(PageLoadStrategy.EAGER);
        eagerOpts.addArguments("--headless=new", "--no-sandbox");
        WebDriver eagerDriver = new ChromeDriver(eagerOpts);

        start = System.currentTimeMillis();
        eagerDriver.get("https://the-internet.herokuapp.com/");
        elapsed = System.currentTimeMillis() - start;
        System.out.println("EAGER   — returned in " + elapsed + "ms, readyState: "
            + ((JavascriptExecutor) eagerDriver).executeScript("return document.readyState"));
        // DOM is ready but resources may still be loading
        System.out.println("Title (EAGER): " + eagerDriver.getTitle());
        eagerDriver.quit();

        // ══════════════════════════════════════════════════════════
        //  5. PageLoadStrategy.NONE
        //     Returns immediately — no wait for any page event
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 5. PageLoadStrategy.NONE ===\n");

        ChromeOptions noneOpts = new ChromeOptions();
        noneOpts.setPageLoadStrategy(PageLoadStrategy.NONE);
        noneOpts.addArguments("--headless=new", "--no-sandbox");
        WebDriver noneDriver = new ChromeDriver(noneOpts);
        noneDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        noneDriver.get("https://the-internet.herokuapp.com/");
        // With NONE, we must manually wait for the DOM to be ready
        new WebDriverWait(noneDriver, Duration.ofSeconds(10)).until(d ->
            "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState"))
        );
        System.out.println("NONE    — readyState after manual wait: "
            + ((JavascriptExecutor) noneDriver).executeScript("return document.readyState"));
        noneDriver.quit();

        // ══════════════════════════════════════════════════════════
        //  6. document.readyState — manual page-load check
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 6. document.readyState ===\n");

        ChromeOptions opts6 = new ChromeOptions();
        opts6.addArguments("--headless=new", "--no-sandbox");
        WebDriver driver6 = new ChromeDriver(opts6);

        driver6.get("https://the-internet.herokuapp.com/login");

        // Helper: wait until document.readyState == "complete"
        waitForPageLoad(driver6, Duration.ofSeconds(15));
        System.out.println("document.readyState: "
            + ((JavascriptExecutor) driver6).executeScript("return document.readyState"));
        System.out.println("Page title: " + driver6.getTitle());
        driver6.quit();

        // ══════════════════════════════════════════════════════════
        //  7. Cookie.Builder — full cookie construction
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 7. Cookie.Builder ===\n");

        ChromeOptions opts7 = new ChromeOptions();
        opts7.addArguments("--headless=new", "--no-sandbox");
        WebDriver driver7 = new ChromeDriver(opts7);
        driver7.get("https://the-internet.herokuapp.com/");

        // Cookie.Builder provides a fluent API for setting all cookie properties
        org.openqa.selenium.Cookie builtCookie = new org.openqa.selenium.Cookie.Builder("session_id", "abc123")
            .domain("the-internet.herokuapp.com")
            .path("/")
            .isHttpOnly(true)
            .isSecure(false)
            .build();

        driver7.manage().addCookie(builtCookie);

        org.openqa.selenium.Cookie retrieved = driver7.manage().getCookieNamed("session_id");
        System.out.println("Cookie name    : " + retrieved.getName());
        System.out.println("Cookie value   : " + retrieved.getValue());
        System.out.println("Cookie domain  : " + retrieved.getDomain());
        System.out.println("Cookie path    : " + retrieved.getPath());
        System.out.println("Cookie isHttpOnly: " + retrieved.isHttpOnly());
        System.out.println("Cookie isSecure  : " + retrieved.isSecure());

        driver7.manage().deleteCookieNamed("session_id");
        driver7.quit();
    }

    // ── Reusable helper: wait until document.readyState == "complete" ──
    public static void waitForPageLoad(WebDriver driver, Duration timeout) {
        new WebDriverWait(driver, timeout).until(d ->
            "complete".equals(
                ((JavascriptExecutor) d).executeScript("return document.readyState")
            )
        );
    }
}
