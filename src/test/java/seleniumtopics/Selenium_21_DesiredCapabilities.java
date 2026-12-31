package seleniumtopics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;

/*
   - DesiredCapabilities in Selenium
   - DesiredCapabilities is a class used to define the browser and execution capabilities before starting a WebDriver session.
   - It allows you to specify configurations such as:
            - Browser name
            - Browser version
            - Operating system
            - Platform
            - Accept insecure SSL certificates
            - Other browser-specific capabilities
   - DesiredCapabilities is a CLASS in org.openqa.selenium.remote that holds key-value pairs of browser capabilities requested for a WebDriver session.

   - History:
        Selenium 2 / 3  — DesiredCapabilities was the PRIMARY way to configure
                          browser settings (browser name, version, platform, etc.)

                                import org.openqa.selenium.WebDriver;
                                import org.openqa.selenium.chrome.ChromeDriver;
                                import org.openqa.selenium.remote.DesiredCapabilities;

                                public class DesiredCapabilitiesExample
                                 {
                                    public static void main(String[] args) {
                                    DesiredCapabilities capabilities = new DesiredCapabilities();
                                    capabilities.setBrowserName("chrome");
                                    capabilities.setAcceptInsecureCerts(true);
                                    WebDriver driver = new ChromeDriver(capabilities);
                                    driver.get("https://www.google.com");
                                    driver.quit();
                                    }
                                 }


        Selenium 4      — DesiredCapabilities is DEPRECATED for local drivers.
                          Browser-specific Options classes (ChromeOptions, FirefoxOptions)
                          are the preferred approach. DesiredCapabilities is still used
                          for RemoteWebDriver / Grid connections.

                                    ChromeOptions options = new ChromeOptions();
                                    options.setAcceptInsecureCerts(true);
                                    options.addArguments("--headless=new");
                                    options.addArguments("--window-size=1920,1080");
                                    WebDriver driver = new ChromeDriver(options);

   - What it is:
        DesiredCapabilities is a CLASS — it stores a Map of capability names to values.
        It implements the Capabilities interface.

   - Key methods:
        Method                             Purpose
        DesiredCapabilities.chrome()   Static factory — creates Chrome caps (deprecated)
        DesiredCapabilities.firefox()  Static factory — creates Firefox caps (deprecated)
        caps.setCapability(name, val)  Set any capability by name and value
        caps.getCapability(name)       Read a capability value
        caps.getBrowserName()          Get the browser name string
        caps.getPlatformName()         Get the platform (OS)
        caps.asMap()                   Convert capabilities to a Map<String, Object>
        caps.merge(other)              Merge two Capabilities objects together

   - Standard capability names (W3C standard):
        "browserName"          "chrome", "firefox", "MicrosoftEdge", "safari"
        "browserVersion"       "latest", "114", etc.
        "platformName"         "WINDOWS", "MAC", "LINUX", "ANY"
        "acceptInsecureCerts"  true / false
        "pageLoad"             "normal", "eager", "none"

   - DesiredCapabilities vs ChromeOptions:
        DesiredCapabilities (old)        ChromeOptions (new, preferred)
        caps.setCapability("arg", val)   options.addArguments("--headless")
        Works with any browser string    Type-safe, browser-specific
        Still used for RemoteWebDriver   Implements Capabilities — can be passed anywhere
        Less IDE support                 Full IDE auto-complete support

   - Interview Questions:
        Q: What is DesiredCapabilities?
        A: A class that stores browser capability settings as key-value pairs.
           Used to configure browser name, version, platform and custom settings
           before creating a WebDriver session. Deprecated for local drivers in
           Selenium 4 — use ChromeOptions/FirefoxOptions instead.

        Q: Is DesiredCapabilities still used in Selenium 4?
        A: Yes, primarily with RemoteWebDriver / Selenium Grid, and when setting
           capabilities not exposed by browser Options classes.

        Q: What is the difference between DesiredCapabilities and ChromeOptions?
        A: DesiredCapabilities is a generic key-value store for any browser.
           ChromeOptions is Chrome-specific with type-safe methods and IDE support.
           ChromeOptions extends AbstractDriverOptions which implements Capabilities,
           so ChromeOptions can be passed anywhere DesiredCapabilities was used.

        Q: How do you merge DesiredCapabilities with ChromeOptions?
        A: ChromeOptions options = new ChromeOptions();
           DesiredCapabilities caps = new DesiredCapabilities();
           caps.setCapability("acceptInsecureCerts", true);
           options.merge(caps);  // ← merge caps INTO options

        Q: What does setCapability() do?
        A: Sets a named capability to a value.
           e.g. caps.setCapability("browserName", "chrome");
 */
public class Selenium_21_DesiredCapabilities {

    public static void main(String[] args) throws Exception {

        // ══════════════════════════════════════════════════════════
        //  1. Create DesiredCapabilities and inspect it
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. Creating DesiredCapabilities ===\n");

        // Create a generic DesiredCapabilities object
        DesiredCapabilities caps = new DesiredCapabilities();

        // Set standard W3C capabilities
        caps.setCapability("browserName",         "chrome");
        caps.setCapability("browserVersion",      "latest");
        caps.setCapability("platformName",        "MAC");
        caps.setCapability("acceptInsecureCerts", true);

        System.out.println("browserName         : " + caps.getBrowserName());
        System.out.println("browserVersion      : " + caps.getCapability("browserVersion"));
        System.out.println("platformName        : " + caps.getCapability("platformName"));
        System.out.println("acceptInsecureCerts : " + caps.getCapability("acceptInsecureCerts"));

        // Convert to Map
        System.out.println("\nAll capabilities as Map:");
        caps.asMap().forEach((k, v) -> System.out.println("  " + k + " = " + v));

        // ══════════════════════════════════════════════════════════
        //  2. DesiredCapabilities merged INTO ChromeOptions
        //     This is the recommended Selenium 4 pattern
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. DesiredCapabilities merged into ChromeOptions ===\n");

        DesiredCapabilities baseCaps = new DesiredCapabilities();
        baseCaps.setCapability("acceptInsecureCerts", true);  // accept self-signed SSL certs

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--headless=new", "--no-sandbox", "--window-size=1920,1080");

        // merge() copies baseCaps capabilities INTO chromeOptions
        chromeOptions.merge(baseCaps);

        System.out.println("acceptInsecureCerts after merge: "
            + chromeOptions.getCapability("acceptInsecureCerts"));

        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/");
        System.out.println("Title (merged caps): " + driver.getTitle());
        driver.quit();

        // ══════════════════════════════════════════════════════════
        //  3. DesiredCapabilities for Firefox
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 3. DesiredCapabilities with Firefox ===\n");

        DesiredCapabilities ffCaps = new DesiredCapabilities();
        ffCaps.setCapability("browserName",         "firefox");
        ffCaps.setCapability("acceptInsecureCerts", true);

        FirefoxOptions ffOptions = new FirefoxOptions();
        ffOptions.addArguments("-headless");
        ffOptions.merge(ffCaps);  // merge caps into Firefox options

        System.out.println("Firefox browserName         : " + ffOptions.getBrowserName());
        System.out.println("Firefox acceptInsecureCerts : "
            + ffOptions.getCapability("acceptInsecureCerts"));

        // Run with Firefox (skipped if Firefox not installed)
        try {
            WebDriver ffDriver = new FirefoxDriver(ffOptions);
            ffDriver.get("https://the-internet.herokuapp.com/");
            System.out.println("Firefox title: " + ffDriver.getTitle());
            ffDriver.quit();
        } catch (Exception e) {
            System.out.println("Firefox skipped: " + e.getMessage().split("\n")[0]);
        }

        // ══════════════════════════════════════════════════════════
        //  4. DesiredCapabilities for RemoteWebDriver (Selenium Grid)
        //     This is the main use case of DesiredCapabilities in Selenium 4
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 4. DesiredCapabilities with RemoteWebDriver (Grid) ===\n");

        // Set browser + platform via DesiredCapabilities for Grid
        DesiredCapabilities gridCaps = new DesiredCapabilities();
        gridCaps.setCapability("browserName",    "chrome");
        gridCaps.setCapability("platformName",   "LINUX");
        gridCaps.setCapability("browserVersion", "latest");

        // Can also pass ChromeOptions directly — more common in Selenium 4
        ChromeOptions gridOptions = new ChromeOptions();
        gridOptions.setCapability("platformName",   "LINUX");
        gridOptions.setCapability("browserVersion", "latest");

        System.out.println("Grid caps (DesiredCapabilities):");
        gridCaps.asMap().forEach((k, v) -> System.out.println("  " + k + " = " + v));

        System.out.println("\nGrid caps (ChromeOptions — preferred in Selenium 4):");
        System.out.println("  browserName  : " + gridOptions.getBrowserName());
        System.out.println("  platformName : " + gridOptions.getCapability("platformName"));

        // Connect to Grid (skipped — requires a running Grid)
        System.out.println("\nGrid connection (requires running Grid at http://localhost:4444):");
        System.out.println("  RemoteWebDriver driver = new RemoteWebDriver(");
        System.out.println("      URI.create(\"http://localhost:4444\").toURL(), gridCaps);");
        System.out.println("  — OR —");
        System.out.println("  RemoteWebDriver driver = new RemoteWebDriver(");
        System.out.println("      URI.create(\"http://localhost:4444\").toURL(), gridOptions);");

        try {
            WebDriver remoteDriver = new RemoteWebDriver(
                URI.create("http://localhost:4444").toURL(), gridCaps
            );
            remoteDriver.get("https://the-internet.herokuapp.com/");
            System.out.println("Remote (Grid) title: " + remoteDriver.getTitle());
            remoteDriver.quit();
        } catch (Exception e) {
            System.out.println("Grid not running: " + e.getMessage().split("\n")[0]);
        }

        // ══════════════════════════════════════════════════════════
        //  5. setCapability vs Options methods — comparison
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 5. DesiredCapabilities vs ChromeOptions comparison ===\n");

        // OLD way — DesiredCapabilities (Selenium 2/3 style, now deprecated for local)
        DesiredCapabilities oldWay = new DesiredCapabilities();
        oldWay.setCapability("browserName",         "chrome");
        oldWay.setCapability("acceptInsecureCerts", true);
        // WebDriver driver = new ChromeDriver(oldWay);  // ← still works but deprecated

        // NEW way — ChromeOptions (Selenium 4 recommended)
        ChromeOptions newWay = new ChromeOptions();
        newWay.setAcceptInsecureCerts(true);           // type-safe method
        newWay.addArguments("--headless=new");
        // WebDriver driver = new ChromeDriver(newWay);  // ← recommended

        System.out.println("Old (DesiredCapabilities):");
        System.out.println("  caps.setCapability(\"acceptInsecureCerts\", true)");
        System.out.println("  caps.setCapability(\"browserName\", \"chrome\")");
        System.out.println();
        System.out.println("New (ChromeOptions — preferred in Selenium 4):");
        System.out.println("  options.setAcceptInsecureCerts(true)  // type-safe");
        System.out.println("  options.getBrowserName() = " + newWay.getBrowserName());
        System.out.println("  Both implement the Capabilities interface.");

        System.out.println("\nDone.");
    }
}
