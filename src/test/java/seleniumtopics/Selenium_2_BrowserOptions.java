package seleniumtopics;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Arrays;

public class Selenium_2_BrowserOptions
{
    public static void main(String[] args)
    {

        ChromeOptions options = new ChromeOptions();

        // Run Chrome in headless mode
        options.addArguments("--headless=new");

        // Open Chrome in incognito mode
        options.addArguments("--incognito");

        // Open Chrome in guest mode
        options.addArguments("--guest");

        // Open Chrome in maximized mode
        options.addArguments("--start-maximized");

        // Open Chrome in fullscreen mode
        options.addArguments("--start-fullscreen");

        // Disable browser notifications
        options.addArguments("--disable-notifications");

        // Disable Chrome extensions
        options.addArguments("--disable-extensions");

        // Disable popup blocking
        options.addArguments("--disable-popup-blocking");

        // Set browser window dimensions
        options.addArguments("--window-size=1920,1080");

        // Accept insecure SSL certificates
        options.setAcceptInsecureCerts(true);

        // Load Chrome extension
        // options.addExtensions(new File("utility/extensions/extension.crx"));

        // Configure experimental options, Example: Disable the Chrome automation-controlled infobar where supported.
        options.setExperimentalOption(
                "excludeSwitches",
                Arrays.asList("enable-automation")
        );

        // Configure page loading strategy NORMAL, EAGER, NONE
             // NORMAL: Waits until the page's load event fires, meaning the document and its dependent resources have finished loading.
             // EAGER: Waits until the DOMContentLoaded event fires, meaning the HTML document is parsed and the DOM is ready, but other resources may still be loading.
             // NONE: Does not wait for any page-load event and returns control to the script without waiting for page loading to complete.


        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println("Title => " + driver.getTitle());
    }
}
