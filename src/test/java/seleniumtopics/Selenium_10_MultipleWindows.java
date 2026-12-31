package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/*
   - Multiple Windows in Selenium
   - New windows can be opened when a user clicks a link (page-triggered) or
     opened programmatically using switchTo().newWindow().
   - Selenium does NOT automatically switch focus to a newly opened window.
   - You must switch manually using switchTo().window(handle).

   - Important window commands:
        Command                                    Purpose
        getWindowHandle()                      Get the current window's handle (String)
        getWindowHandles()                     Get all open window handles (Set<String>)
        switchTo().window(handle)              Switch focus to a specific window
        switchTo().newWindow(WindowType.TAB)   Open & switch to a new browser tab
        switchTo().newWindow(WindowType.WINDOW) Open & switch to a new browser window
        close()                                Close the CURRENT window only
        quit()                                 Close ALL windows and end session

   - Pattern to switch to a page-triggered window:
        1. Store parent handle: String parent = driver.getWindowHandle()
        2. Click the link that opens a new window.
        3. Wait: wait.until(ExpectedConditions.numberOfWindowsToBe(2))
        4. Loop getWindowHandles() to find the handle != parent.
        5. driver.switchTo().window(childHandle)
        6. Interact, then driver.close()
        7. driver.switchTo().window(parent) to return.

   - Interview Questions:
        Q: How do you switch to a new window opened by clicking a link?
        A: Store the parent handle, click the link, wait for numberOfWindowsToBe(2),
           loop getWindowHandles() to find the new handle, then switchTo().window(newHandle).

        Q: What is the difference between getWindowHandle() and getWindowHandles()?
        A: getWindowHandle() returns a String (current window ID).
           getWindowHandles() returns a Set<String> of ALL open window IDs.

        Q: Difference between close() and quit()?
        A: close() closes only the current window/tab.
           quit() closes all windows and ends the entire WebDriver session.

        Q: Does Selenium automatically switch to a new window?
        A: No. You must switch manually using switchTo().window(handle).
 */
public class Selenium_10_MultipleWindows {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/windows");

        // ══════════════════════════════════════════════════════════
        //  Scenario 1 : Page-triggered window (clicking a link)
        // ══════════════════════════════════════════════════════════
        System.out.println("=== Scenario 1: Page-triggered Window ===\n");

        // 1. Store parent window handle
        String parentHandle = driver.getWindowHandle();
        System.out.println("Parent handle : " + parentHandle);
        System.out.println("Parent title  : " + driver.getTitle());
        System.out.println("Windows open  : " + driver.getWindowHandles().size());

        // 2. Click the link that opens a new window
        driver.findElement(By.linkText("Click Here")).click();

        // 3. Wait until 2 windows are open
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        System.out.println("\nWindows after click: " + driver.getWindowHandles().size());

        // 4. Find the child window handle
        String childHandle = null;
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parentHandle)) {
                childHandle = handle;
                break;
            }
        }

        // 5. Switch to child window
        driver.switchTo().window(childHandle);
        System.out.println("Switched to child");
        System.out.println("Child title   : " + driver.getTitle());
        System.out.println("Child URL     : " + driver.getCurrentUrl());
        System.out.println("Child heading : " + driver.findElement(By.tagName("h3")).getText());

        // 6. Close child and switch back to parent
        driver.close();
        driver.switchTo().window(parentHandle);
        System.out.println("\nClosed child. Back to parent.");
        System.out.println("Parent title  : " + driver.getTitle());
        System.out.println("Windows open  : " + driver.getWindowHandles().size());

        // ══════════════════════════════════════════════════════════
        //  Scenario 2 : Open new TAB programmatically
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 2: Open New TAB ===\n");

        driver.switchTo().newWindow(WindowType.TAB);   // opens & switches automatically
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("New tab title : " + driver.getTitle());
        System.out.println("New tab URL   : " + driver.getCurrentUrl());
        System.out.println("Windows open  : " + driver.getWindowHandles().size());

        driver.close();
        driver.switchTo().window(parentHandle);
        System.out.println("Closed tab. Back to parent.");

        // ══════════════════════════════════════════════════════════
        //  Scenario 3 : Open new WINDOW programmatically
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 3: Open New WINDOW ===\n");

        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        System.out.println("New window title : " + driver.getTitle());
        System.out.println("Windows open     : " + driver.getWindowHandles().size());

        driver.close();
        driver.switchTo().window(parentHandle);
        System.out.println("Closed new window. Back to parent.");
        System.out.println("Windows open     : " + driver.getWindowHandles().size());

        driver.quit();
    }
}
