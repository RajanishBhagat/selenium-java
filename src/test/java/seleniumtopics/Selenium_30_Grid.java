package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;

/*
   - Selenium Grid and RemoteWebDriver
   - Selenium Grid routes WebDriver commands to browser nodes on remote machines.
   - Use RemoteWebDriver to connect to a Grid hub instead of a local driver.

   - Grid topology:
        Hub  → Receives test commands and routes to available Nodes
        Node → Runs the actual browser sessions

   - Selenium 4 Grid modes:
        1. Standalone    — Hub + Node in a single process (simplest, single machine)
        2. Hub/Node      — Hub and Nodes as separate processes (multi-machine)
        3. Distributed   — Fully distributed components (Router, Distributor, etc.)
        4. Docker Compose — Hub + Chrome/Firefox nodes as Docker containers

   - Start Grid (Standalone):
        java -jar selenium-server-4.x.x.jar standalone
        → Grid UI: http://localhost:4444/ui

   - Start Grid (Hub + Node separately):
        java -jar selenium-server-4.x.x.jar hub
        java -jar selenium-server-4.x.x.jar node --hub http://localhost:4444

   - Connect from test code:
        RemoteWebDriver driver = new RemoteWebDriver(
            URI.create("http://localhost:4444").toURL(),
            new ChromeOptions()
        );

   - Docker Compose Grid (simplest for CI):
        services:
          selenium-hub:
            image: selenium/hub:4.x.x
            ports: ["4444:4444"]
          chrome:
            image: selenium/node-chrome:4.x.x
            depends_on: [selenium-hub]

   - Interview Questions:
        Q: What is Selenium Grid?
        A: A tool that allows running WebDriver tests on multiple browser/OS
           combinations simultaneously across a network of machines.

        Q: What is RemoteWebDriver?
        A: A WebDriver implementation that communicates with a remote browser
           via the Grid hub over HTTP rather than starting a local browser.

        Q: What is LocalFileDetector?
        A: When uploading files via RemoteWebDriver, LocalFileDetector transfers
           the local file to the remote node before sendKeys() delivers the path.

        Q: Difference between Hub and Node in Selenium Grid?
        A: Hub receives test commands and distributes them to Nodes.
           Nodes register with the Hub and execute browser sessions.

        Q: How do you run cross-browser tests with Grid?
        A: Create RemoteWebDriver with different Capabilities (ChromeOptions,
           FirefoxOptions, EdgeOptions) pointing to the same Grid hub URL.
 */
public class Selenium_30_Grid {

    // Grid hub URL — update this to match your Grid's address
    private static final String GRID_URL = "http://localhost:4444";

    // ── Helper: create RemoteWebDriver for given browser ──────────
    public static RemoteWebDriver createRemoteDriver(String browser) throws Exception {
        return switch (browser.toLowerCase()) {
            case "chrome"  -> new RemoteWebDriver(
                URI.create(GRID_URL).toURL(), new ChromeOptions());
            case "firefox" -> new RemoteWebDriver(
                URI.create(GRID_URL).toURL(), new FirefoxOptions());
            case "edge"    -> new RemoteWebDriver(
                URI.create(GRID_URL).toURL(), new EdgeOptions());
            default -> throw new IllegalArgumentException("Unsupported: " + browser);
        };
    }

    // ── Helper: run smoke test on any driver ──────────────────────
    private static void runTest(WebDriver driver, String browser) {
        try {
            driver.get("https://the-internet.herokuapp.com/login");
            System.out.println("[" + browser + "] Title : " + driver.getTitle());

            driver.findElement(By.id("username")).sendKeys("tomsmith");
            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
            driver.findElement(By.cssSelector("button.radius")).click();

            boolean passed = driver.getCurrentUrl().contains("/secure");
            System.out.println("[" + browser + "] Login : " + (passed ? "PASS ✅" : "FAIL ❌"));
        } finally {
            driver.quit();
        }
    }

    // ── Main ──────────────────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("=== Selenium Grid Demo ===\n");
        System.out.println("Grid URL : " + GRID_URL);
        System.out.println("Grid UI  : " + GRID_URL + "/ui\n");
        System.out.println("NOTE: Requires a running Selenium Grid at " + GRID_URL);
        System.out.println("      Start with: java -jar selenium-server-4.x.x.jar standalone\n");

        // ── Run on Chrome via Grid ────────────────────────────────
        System.out.println("--- Chrome via Grid ---");
        try {
            RemoteWebDriver chromeDriver = createRemoteDriver("chrome");
            // Enable local file upload from the test machine to the remote node
            chromeDriver.setFileDetector(new LocalFileDetector());
            runTest(chromeDriver, "Chrome");
        } catch (Exception e) {
            System.out.println("[Chrome] Grid not running — " + e.getMessage().split("\n")[0]);
        }

        // ── Run on Firefox via Grid ───────────────────────────────
        System.out.println("\n--- Firefox via Grid ---");
        try {
            RemoteWebDriver firefoxDriver = createRemoteDriver("firefox");
            firefoxDriver.setFileDetector(new LocalFileDetector());
            runTest(firefoxDriver, "Firefox");
        } catch (Exception e) {
            System.out.println("[Firefox] Grid not running — " + e.getMessage().split("\n")[0]);
        }

        // ── Demonstrate Grid setup instructions ───────────────────
        System.out.println("\n=== Grid Setup Reference ===\n");

        System.out.println("1. STANDALONE (simplest — all in one process):");
        System.out.println("   java -jar selenium-server-4.x.x.jar standalone");
        System.out.println("   Open: http://localhost:4444/ui\n");

        System.out.println("2. HUB + NODE (separate processes):");
        System.out.println("   java -jar selenium-server-4.x.x.jar hub");
        System.out.println("   java -jar selenium-server-4.x.x.jar node --hub http://localhost:4444\n");

        System.out.println("3. DOCKER COMPOSE:");
        System.out.println("   version: '3'");
        System.out.println("   services:");
        System.out.println("     selenium-hub:");
        System.out.println("       image: selenium/hub:4.x.x");
        System.out.println("       ports: ['4444:4444']");
        System.out.println("     chrome:");
        System.out.println("       image: selenium/node-chrome:4.x.x");
        System.out.println("       depends_on: [selenium-hub]");
        System.out.println("   Run: docker compose up -d\n");

        System.out.println("4. CONNECT FROM CODE:");
        System.out.println("   RemoteWebDriver driver = new RemoteWebDriver(");
        System.out.println("       URI.create(\"http://localhost:4444\").toURL(),");
        System.out.println("       new ChromeOptions()");
        System.out.println("   );");
    }
}
