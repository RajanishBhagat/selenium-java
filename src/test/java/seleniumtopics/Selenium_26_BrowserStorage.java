package seleniumtopics;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
   - Browser Storage in Selenium
   - Selenium does not have built-in commands for localStorage or sessionStorage.
   - Use JavascriptExecutor to execute the browser's Web Storage API.
   - Always navigate to the target domain FIRST before reading/writing storage,
     because storage is origin-scoped.

   - localStorage vs sessionStorage:
        Feature               localStorage               sessionStorage
        Lifetime              Until explicitly cleared    Cleared on tab/browser close
        Tab scope             Shared across all tabs      Isolated per tab
        Window scope          Shared across windows       Isolated per window
        Capacity              ~5–10 MB                   ~5 MB
        Access                window.localStorage        window.sessionStorage

   - localStorage JavaScript API:
        Command                               Purpose
        localStorage.setItem(key, value)   Store a key-value pair
        localStorage.getItem(key)          Read a value by key
        localStorage.removeItem(key)       Delete a specific item
        localStorage.clear()               Delete all items
        localStorage.length                Number of stored items
        localStorage.key(index)            Get key name by index

   - Interview Questions:
        Q: How do you access localStorage in Selenium?
        A: Use JavascriptExecutor:
           js.executeScript("window.localStorage.setItem('key','value')");
           String val = (String)js.executeScript("return window.localStorage.getItem('key')");

        Q: Difference between localStorage and sessionStorage?
        A: localStorage persists until cleared; sessionStorage is cleared
           when the browser tab or window is closed.

        Q: Can Selenium read localStorage from a different domain?
        A: No. Storage is origin-scoped; you must be on the target domain first.

        Q: How do you clear all localStorage items?
        A: js.executeScript("window.localStorage.clear()");
 */
public class Selenium_26_BrowserStorage {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Must navigate to the domain first — storage is origin-scoped
        driver.get("https://the-internet.herokuapp.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // ══════════════════════════════════════════════════════════
        //  localStorage
        // ══════════════════════════════════════════════════════════
        System.out.println("=== localStorage ===\n");

        // Set items
        js.executeScript("window.localStorage.setItem('username', 'tomsmith')");
        js.executeScript("window.localStorage.setItem('theme',    'dark')");
        js.executeScript("window.localStorage.setItem('language', 'en')");
        js.executeScript("window.localStorage.setItem('token',    'abc123xyz')");
        System.out.println("4 items added.");

        // Get specific item
        String username = (String) js.executeScript("return window.localStorage.getItem('username')");
        String theme    = (String) js.executeScript("return window.localStorage.getItem('theme')");
        System.out.println("username : " + username);
        System.out.println("theme    : " + theme);

        // Count items
        Long count = (Long) js.executeScript("return window.localStorage.length");
        System.out.println("Total items: " + count);

        // Print all key-value pairs using index
        System.out.println("\nAll localStorage entries:");
        for (int i = 0; i < count; i++) {
            String key   = (String) js.executeScript("return window.localStorage.key(" + i + ")");
            String value = (String) js.executeScript("return window.localStorage.getItem('" + key + "')");
            System.out.println("  [" + i + "] " + key + " = " + value);
        }

        // Remove a specific item
        js.executeScript("window.localStorage.removeItem('theme')");
        System.out.println("\nAfter removeItem('theme'): "
            + js.executeScript("return window.localStorage.getItem('theme)"));
        System.out.println("Length now: " + js.executeScript("return window.localStorage.length"));

        // Clear all items
        js.executeScript("window.localStorage.clear()");
        System.out.println("After clear() — length: "
            + js.executeScript("return window.localStorage.length"));

        // ══════════════════════════════════════════════════════════
        //  sessionStorage
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== sessionStorage ===\n");

        js.executeScript("window.sessionStorage.setItem('sessionUser',  'admin')");
        js.executeScript("window.sessionStorage.setItem('sessionToken', 'sess_abc_123')");
        js.executeScript("window.sessionStorage.setItem('step',         '2')");

        String sessionUser  = (String) js.executeScript("return window.sessionStorage.getItem('sessionUser')");
        String sessionToken = (String) js.executeScript("return window.sessionStorage.getItem('sessionToken')");
        System.out.println("sessionUser  : " + sessionUser);
        System.out.println("sessionToken : " + sessionToken);

        Long sessionCount = (Long) js.executeScript("return window.sessionStorage.length");
        System.out.println("sessionStorage length: " + sessionCount);

        // Clear session storage
        js.executeScript("window.sessionStorage.clear()");
        System.out.println("After clear() — sessionStorage length: "
            + js.executeScript("return window.sessionStorage.length"));

        driver.quit();
    }
}
