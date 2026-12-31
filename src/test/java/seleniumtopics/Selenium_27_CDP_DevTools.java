package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v137.emulation.Emulation;
import org.openqa.selenium.devtools.v137.log.Log;
import org.openqa.selenium.devtools.v137.network.Network;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

/*
   - Selenium 4 CDP (Chrome DevTools Protocol) Commands
   - Selenium 4 introduced direct access to Chrome DevTools Protocol via:
        1. executeCdpCommand()   — raw CDP, no version-specific import needed
        2. DevTools typed API    — strongly typed, requires version-specific import

   - CDP allows automation of things WebDriver cannot do:
        - Override geolocation
        - Throttle/emulate network conditions
        - Block specific URLs
        - Capture console/network logs
        - Take full-page screenshots
        - Emulate timezone
        - Set device metrics (mobile emulation)

   - executeCdpCommand(String method, Map<String, Object> params):
        - Works with any CDP method name as a String.
        - No dependency on a version-specific package.
        - Less type-safe but always version-agnostic.

   - DevTools typed API:
        - Requires org.openqa.selenium.devtools.v<N> imports.
        - Strongly typed with auto-complete support.
        - Must update import version when upgrading Chrome.

   - NOTE: Update the import version (v137) to match your installed Chrome version.
     Check Chrome version: chrome://settings/help
     Then update: org.openqa.selenium.devtools.v<YOUR_VERSION>

   - Interview Questions:
        Q: What is CDP in Selenium 4?
        A: Chrome DevTools Protocol is a debugging interface built into Chrome.
           Selenium 4 exposes it via executeCdpCommand() and the DevTools typed API,
           enabling features like geolocation override, network throttling and
           console log capture.

        Q: Difference between executeCdpCommand() and the DevTools typed API?
        A: executeCdpCommand() takes a raw CDP method String and Map — works
           across Chrome versions without import changes. The typed DevTools API
           uses version-specific imports and provides type safety.

        Q: How do you capture browser console errors in Selenium?
        A: Use the CDP Log domain:
           devTools.send(Log.enable());
           devTools.addListener(Log.entryAdded(), entry -> ...);
 */
public class Selenium_27_CDP_DevTools {

    public static void main(String[] args) throws Exception {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // ── Obtain the DevTools session ────────────────────────────
        DevTools devTools = driver.getDevTools();
        devTools.createSession();

        // ══════════════════════════════════════════════════════════
        //  1. executeCdpCommand — Override Geolocation
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. Geolocation Override (executeCdpCommand) ===\n");

        driver.executeCdpCommand("Emulation.setGeolocationOverride", Map.of(
            "latitude",  28.6139,   // New Delhi
            "longitude", 77.2090,
            "accuracy",  100.0
        ));

        driver.get("https://the-internet.herokuapp.com/geolocation");
        driver.findElement(By.cssSelector("#content button")).click();

        Thread.sleep(2000);  // let the geolocation callback complete

        try {
            String location = driver.findElement(By.id("demo")).getText();
            System.out.println("Location result: " + location);
        } catch (Exception e) {
            System.out.println("Geolocation result: (check the page manually)");
        }

        // ══════════════════════════════════════════════════════════
        //  2. executeCdpCommand — Block specific URLs
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. Block URLs (executeCdpCommand) ===\n");

        driver.executeCdpCommand("Network.enable", Map.of());
        driver.executeCdpCommand("Network.setBlockedURLs",
            Map.of("urls", List.of("*.png", "*.jpg", "*analytics*"))
        );

        driver.get("https://the-internet.herokuapp.com/");
        System.out.println("Page loaded with images and analytics blocked.");
        System.out.println("Title: " + driver.getTitle());

        // Disable URL blocking
        driver.executeCdpCommand("Network.setBlockedURLs", Map.of("urls", List.of()));
        driver.executeCdpCommand("Network.disable", Map.of());

        // ══════════════════════════════════════════════════════════
        //  3. executeCdpCommand — Network Throttling (Slow 3G)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 3. Network Throttling (executeCdpCommand) ===\n");

        driver.executeCdpCommand("Network.enable", Map.of());
        driver.executeCdpCommand("Network.emulateNetworkConditions", Map.of(
            "offline",           false,
            "latency",           400,              // ms
            "downloadThroughput", 500 * 1024 / 8, // bytes/sec (~500 kbps)
            "uploadThroughput",   100 * 1024 / 8
        ));
        System.out.println("Slow 3G throttling applied.");

        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("Page loaded under throttling: " + driver.getTitle());

        // Disable throttling
        driver.executeCdpCommand("Network.emulateNetworkConditions", Map.of(
            "offline",            false,
            "latency",            0,
            "downloadThroughput", -1,
            "uploadThroughput",   -1
        ));
        System.out.println("Throttling removed.");

        // ══════════════════════════════════════════════════════════
        //  4. DevTools Typed API — Capture Console Logs (Log domain)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 4. Capture Console Logs (DevTools typed API) ===\n");

        List<String> consoleLogs = new CopyOnWriteArrayList<>();

        devTools.send(Log.enable());
        devTools.addListener(Log.entryAdded(), entry -> {
            String msg = "[" + entry.getLevel() + "] " + entry.getText();
            consoleLogs.add(msg);
            System.out.println("Console log captured: " + msg);
        });

        // /javascript_error page fires a JS error on load
        driver.get("https://the-internet.herokuapp.com/javascript_error");
        Thread.sleep(1500);  // let the onload error fire

        System.out.println("Total console entries captured: " + consoleLogs.size());
        devTools.send(Log.disable());

        // ══════════════════════════════════════════════════════════
        //  5. DevTools Typed API — Monitor Network Requests
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 5. Monitor Network Requests (DevTools typed API) ===\n");

        List<String> requestUrls = new CopyOnWriteArrayList<>();

        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
        devTools.addListener(Network.requestWillBeSent(), request ->
            requestUrls.add(request.getRequest().getUrl())
        );

        driver.get("https://the-internet.herokuapp.com/");
        Thread.sleep(2000);

        System.out.println("Network requests captured: " + requestUrls.size());
        requestUrls.stream().limit(5).forEach(url -> System.out.println("  " + url));

        devTools.send(Network.disable());

        // ══════════════════════════════════════════════════════════
        //  6. DevTools Typed API — Timezone Override
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 6. Timezone Override (DevTools typed API) ===\n");

        devTools.send(Emulation.setTimezoneOverride("America/New_York"));

        driver.get("https://the-internet.herokuapp.com/");
        String nyTime = (String) driver.executeScript(
            "return new Date().toLocaleString('en-US', {timeZone: 'America/New_York'})"
        );
        System.out.println("New York time: " + nyTime);

        devTools.send(Emulation.setTimezoneOverride("Asia/Kolkata"));
        String istTime = (String) driver.executeScript(
            "return new Date().toLocaleString('en-IN', {timeZone: 'Asia/Kolkata'})"
        );
        System.out.println("IST time     : " + istTime);

        // ══════════════════════════════════════════════════════════
        //  7. executeCdpCommand — Full-Page Screenshot
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 7. Full-Page Screenshot (executeCdpCommand) ===\n");

        driver.get("https://the-internet.herokuapp.com/");

        @SuppressWarnings("unchecked")
        Map<String, Object> result = (Map<String, Object>) driver.executeCdpCommand(
            "Page.captureScreenshot",
            Map.of("format", "png", "captureBeyondViewport", true)
        );

        byte[] pngBytes = Base64.getDecoder().decode((String) result.get("data"));
        Path screenshotPath = Path.of("screenshots", "fullpage_cdp.png");
        Files.createDirectories(screenshotPath.getParent());
        Files.write(screenshotPath, pngBytes);
        System.out.println("Full-page screenshot saved: " + screenshotPath.toAbsolutePath());
        System.out.println("Screenshot size: " + pngBytes.length + " bytes");

        driver.quit();
    }
}
