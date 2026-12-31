package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

/*
   - Mobile Emulation in Selenium (Chrome DevTools)
   - Chrome's built-in Device Mode emulates mobile devices by:
       1. Resizing the viewport to match the device screen size.
       2. Setting the device pixel ratio (DPR).
       3. Setting the user agent string to the mobile device string.
       4. Enabling touch events.
   - Configure via ChromeOptions using the "mobileEmulation" experimental option.

   - Two approaches:
        A) Device Name   — use a predefined Chrome device name (e.g. "Pixel 7")
        B) Device Metrics — specify width, height, pixelRatio and userAgent manually

   - Common device names (from Chrome DevTools):
        "Pixel 7"            "Pixel 5"            "iPhone 14 Pro Max"
        "iPhone SE"          "iPad Mini"           "Galaxy S20 Ultra"
        "Surface Pro 7"      "Nest Hub"

   - Interview Questions:
        Q: How do you perform mobile testing in Selenium?
        A: Use Chrome's mobile emulation via ChromeOptions:
           options.setExperimentalOption("mobileEmulation", Map.of("deviceName","Pixel 7"))
           This sets the viewport, DPR and user agent for the named device.

        Q: What is the difference between mobile emulation and real device testing?
        A: Mobile emulation runs in a desktop Chrome with device settings simulated.
           Real device testing requires Appium + a physical or virtual mobile device.

        Q: Can you emulate a custom device (not in Chrome's list)?
        A: Yes — use deviceMetrics with width, height, pixelRatio, and userAgent.

        Q: Does mobile emulation enable touch events?
        A: Yes — Chrome's mobile emulation enables touch events, allowing pointer
           interactions to behave like a touchscreen.
 */
public class Selenium_28_MobileEmulation {

    public static void main(String[] args) throws InterruptedException {

        // ══════════════════════════════════════════════════════════
        //  Approach A — Device Name (predefined Chrome device)
        // ══════════════════════════════════════════════════════════
        System.out.println("=== Approach A: Device Name Emulation ===\n");

        ChromeOptions pixelOptions = new ChromeOptions();
        pixelOptions.setExperimentalOption("mobileEmulation", Map.of("deviceName", "Pixel 7"));

        WebDriver pixelDriver = new ChromeDriver(pixelOptions);
        pixelDriver.get("https://the-internet.herokuapp.com/");

        Dimension pixelSize = pixelDriver.manage().window().getSize();
        System.out.println("Device         : Pixel 7");
        System.out.println("Viewport width : " + pixelSize.getWidth());
        System.out.println("Viewport height: " + pixelSize.getHeight());
        System.out.println("Title          : " + pixelDriver.getTitle());

        // Check user agent reflects mobile
        String uaPixel = (String) ((org.openqa.selenium.JavascriptExecutor) pixelDriver)
            .executeScript("return navigator.userAgent;");
        System.out.println("User agent     : " + uaPixel.substring(0, Math.min(80, uaPixel.length())));
        pixelDriver.quit();

        // ── iPhone SE ────────────────────────────────────────────
        System.out.println("\n--- iPhone SE ---");
        ChromeOptions iphoneOptions = new ChromeOptions();
        iphoneOptions.setExperimentalOption("mobileEmulation", Map.of("deviceName", "iPhone SE"));

        WebDriver iphoneDriver = new ChromeDriver(iphoneOptions);
        iphoneDriver.get("https://the-internet.herokuapp.com/login");

        Dimension iphoneSize = iphoneDriver.manage().window().getSize();
        System.out.println("Device         : iPhone SE");
        System.out.println("Viewport width : " + iphoneSize.getWidth());
        System.out.println("Viewport height: " + iphoneSize.getHeight());
        System.out.println("Title          : " + iphoneDriver.getTitle());
        iphoneDriver.quit();

        // ══════════════════════════════════════════════════════════
        //  Approach B — Custom Device Metrics
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Approach B: Custom Device Metrics ===\n");

        Map<String, Object> deviceMetrics = new HashMap<>();
        deviceMetrics.put("width",       390);
        deviceMetrics.put("height",      844);
        deviceMetrics.put("pixelRatio",  3.0);
        deviceMetrics.put("touch",       true);

        Map<String, Object> mobileEmulation = new HashMap<>();
        mobileEmulation.put("deviceMetrics", deviceMetrics);
        mobileEmulation.put("userAgent",
            "Mozilla/5.0 (Linux; Android 12; Pixel 6) AppleWebKit/537.36 "
          + "(KHTML, like Gecko) Chrome/114.0.0.0 Mobile Safari/537.36"
        );

        ChromeOptions customOptions = new ChromeOptions();
        customOptions.setExperimentalOption("mobileEmulation", mobileEmulation);

        WebDriver customDriver = new ChromeDriver(customOptions);
        customDriver.get("https://the-internet.herokuapp.com/");

        Dimension customSize = customDriver.manage().window().getSize();
        System.out.println("Custom device  : 390 x 844  pixelRatio=3.0");
        System.out.println("Viewport width : " + customSize.getWidth());
        System.out.println("Viewport height: " + customSize.getHeight());
        System.out.println("Title          : " + customDriver.getTitle());

        String uaCustom = (String) ((org.openqa.selenium.JavascriptExecutor) customDriver)
            .executeScript("return navigator.userAgent;");
        System.out.println("User agent     : " + uaCustom.substring(0, Math.min(80, uaCustom.length())));

        // ── Interact on the mobile-emulated page ──────────────────
        customDriver.get("https://the-internet.herokuapp.com/login");
        customDriver.findElement(By.id("username")).sendKeys("tomsmith");
        customDriver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        customDriver.findElement(By.cssSelector("button.radius")).click();

        boolean loggedIn = customDriver.getCurrentUrl().contains("/secure");
        System.out.println("Login on mobile: " + (loggedIn ? "PASS ✅" : "FAIL ❌"));

        customDriver.quit();
    }
}
