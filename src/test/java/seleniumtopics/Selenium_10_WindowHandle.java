package seleniumtopics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 - Selenium provides window-handling methods to manage multiple browser windows and tabs.
 - Important Selenium Window Commands
            Command	                    Purpose
            getWindowHandle()	        Returns the current window ID.
            getWindowHandles()	        Returns the IDs of all open windows.
            switchTo().window()	        Switches control to another window or tab.
            getTitle()	                Gets the title of the current window.
            getCurrentUrl()	            Gets the URL of the current window.
            close()	                    Closes the current browser window.
            quit()	                    Closes all browser windows and ends the WebDriver session.
            switchTo().newWindow(WindowType.TAB)	Opens a new browser tab and switches to it.
            switchTo().newWindow(WindowType.WINDOW)	Opens a new browser window and switches to it.

  - Important Interview Points
        1. getWindowHandle() returns a single window ID.
        2. getWindowHandles() returns a set of all window IDs.
        3. Selenium does not automatically switch to a newly opened window.
        4. close() closes only the current window.
        5. quit() closes all browser windows.
        6. Always switch to the required window before interacting with its elements.

  - Interview Tip: The most commonly asked scenario is switching between parent and child windows using getWindowHandle(), getWindowHandles(), and switchTo().window().

  - Get Current Window Handle
            String windowID = driver.getWindowHandle();
            System.out.println("Current Window ID: " + windowID);

   - Get All Window Handles
            Set<String> windowIDs = driver.getWindowHandles();
                for(String id : windowIDs)
                {
                    System.out.println("Window ID: " + id);
                }

   - Switch Between Multiple Windows
                String parentWindow = driver.getWindowHandle();

                // Click to open a new window
                driver.findElement(By.id("openWindow")).click();

                // Get all window handles
                Set<String> windowIDs = driver.getWindowHandles();

                // Switch to child window
                for(String id : windowIDs)
                {
                    if(!id.equals(parentWindow))
                    {
                        driver.switchTo().window(id);
                        break;
                    }
                }
                System.out.println(driver.getTitle());

    - Switch Back to Parent Window
            driver.switchTo().window(parentWindow);

    - Open a New Browser Tab
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://www.google.com");

    - Open a New Browser Window
            driver.switchTo().newWindow(WindowType.WINDOW);
            driver.get("https://www.amazon.com");

    -

 */
public class Selenium_10_WindowHandle
{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.selenium.dev/");

        // Get parent window ID
        String parentWindow = driver.getWindowHandle();

        // Open new tab
        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://www.google.com");

        // Get child window ID
        String childWindow = driver.getWindowHandle();

        System.out.println("Parent Window: " + parentWindow);
        System.out.println("Child Window: " + childWindow);

        // Switch to parent window
        driver.switchTo().window(parentWindow);

        System.out.println("Parent Title: " + driver.getTitle());

        // Switch to child window
        driver.switchTo().window(childWindow);

        System.out.println("Child Title: " + driver.getTitle());

        // Close current window
        driver.close();

        // Switch back to parent
        driver.switchTo().window(parentWindow);

        // Close all windows
        driver.quit();
    }
}
