package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/*
   - Multi-Browser Testing in Selenium
   - Selenium supports Chrome, Firefox, Edge and Safari.
   - A Browser Factory method (or switch/case) creates the right driver
     based on a parameter — this avoids duplicating setup code.
   - Selenium Manager (Selenium 4.6+) downloads the matching driver binary
     automatically for Chrome, Firefox and Edge.

   - Browser driver classes:
        Browser       Driver Class       Options Class
        Chrome        ChromeDriver       ChromeOptions
        Firefox       FirefoxDriver      FirefoxOptions
        Edge          EdgeDriver         EdgeOptions
        Safari        SafariDriver       SafariOptions  (macOS only)

   - Headless mode per browser:
        Chrome     --headless=new          (new headless engine)
        Firefox    -headless               (note: single dash)
        Edge       --headless=new

   - Interview Questions:
        Q: How do you run tests on multiple browsers in Selenium?
        A: Create a browser factory method that accepts the browser name and
           returns the appropriate WebDriver instance. Pass the browser name
           via TestNG @Parameters or a system property.

        Q: What is Selenium Manager?
        A: Built into Selenium 4.6+, it auto-downloads the correct browser
           driver (chromedriver, geckodriver, msedgedriver) without manual setup.

        Q: How do you run tests headless in Firefox?
        A: firefoxOptions.addArguments("-headless")  (single dash, not double)

        Q: What is the difference between ChromeOptions and ChromeDriver?
        A: ChromeOptions is a class for configuring Chrome launch settings.
           ChromeDriver is the class that starts Chrome using those options.
 */
public class Selenium_22_MultiBrowser {

    // ── Browser Factory Method ────────────────────────────────────
    public static WebDriver createDriver(String browser, boolean headless) {
        return switch (browser.toLowerCase()) {

            case "chrome" -> {
                ChromeOptions opts = new ChromeOptions();
                if (headless) {
                    opts.addArguments("--headless=new");
                }
                opts.addArguments("--window-size=1920,1080");
                opts.addArguments("--no-sandbox");
                opts.addArguments("--disable-dev-shm-usage");
                yield new ChromeDriver(opts);          // yield return a value from a switch expression.
            }

            case "firefox" -> {
                FirefoxOptions opts = new FirefoxOptions();
                if (headless) {
                    opts.addArguments("-headless");   // single dash for Firefox
                }
                yield new FirefoxDriver(opts);
            }

            case "edge" -> {
                EdgeOptions opts = new EdgeOptions();
                {
                    if (headless) opts.addArguments("--headless=new");
                }
                opts.addArguments("--window-size=1920,1080");
                yield new EdgeDriver(opts);
            }

            default -> throw new IllegalArgumentException(
                "Unsupported browser: '" + browser + "'. Use chrome, firefox or edge."
            );
        };
    }

    // ── Helper: run a quick smoke test on any driver ──────────────
    private static void runSmokeTest(WebDriver driver, String browser) {
        try {
            driver.get("https://the-internet.herokuapp.com/login");
            System.out.println("[" + browser.toUpperCase() + "] Title : " + driver.getTitle());
            System.out.println("[" + browser.toUpperCase() + "] URL   : " + driver.getCurrentUrl());

            driver.findElement(By.id("username")).sendKeys("tomsmith");
            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
            driver.findElement(By.cssSelector("button.radius")).click();

            boolean loggedIn = driver.getCurrentUrl().contains("/secure");
            System.out.println("[" + browser.toUpperCase() + "] Login : " + (loggedIn ? "PASS ✅" : "FAIL ❌"));
        } finally {
            driver.quit();
        }
    }

    // ── Main ──────────────────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("=== Multi-Browser Testing ===\n");

        // Run on Chrome (headless)
        System.out.println("--- Chrome (headless) ---");
        runSmokeTest(createDriver("chrome", true), "chrome");

        // Run on Firefox (headless)
        // Comment out if Firefox is not installed
        System.out.println("\n--- Firefox (headless) ---");
        try {
            runSmokeTest(createDriver("firefox", true), "firefox");
        } catch (Exception e) {
            System.out.println("[FIREFOX] Skipped — " + e.getMessage());
        }

        // Run on Edge (headless)
        // Comment out if Edge is not installed
        System.out.println("\n--- Edge (headless) ---");
        try {
            runSmokeTest(createDriver("edge", true), "edge");
        } catch (Exception e) {
            System.out.println("[EDGE] Skipped — " + e.getMessage());
        }

        System.out.println("\nMulti-browser run complete.");
    }
}
