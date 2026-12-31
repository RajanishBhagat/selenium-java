package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

/*
   - Selenium Frames / iFrames Commands : Selenium handles frames and iframes using driver.switchTo().
   - WebDriver must switch into a frame before interacting with elements inside it, and switch back to the main page when finished.
   - Frame Handling Commands
        Command	                                     Purpose
        switchTo().frame(int index)	            Switch using frame index
        switchTo().frame(String name)	        Switch using frame name or ID
        switchTo().frame(WebElement)	        Switch using frame WebElement
        switchTo().parentFrame()	            Switch to immediate parent frame
        switchTo().defaultContent()	            Switch to main page
        findElements(By.tagName("iframe"))	    Find all iframe elements

   - Difference Between parentFrame() and defaultContent()
            parentFrame()	                        defaultContent()
            Moves one level up	                Returns to top-level page
            Useful for nested frames	        Useful to exit all frames
            From inner frame to outer frame	    From any frame to main document

   - Handling Nested Frames

            WebDriver driver = new ChromeDriver();

            driver.get("https://example.com");

            // Outer frame
            driver.switchTo().frame("outerFrame");

            // Inner frame
            driver.switchTo().frame("innerFrame");

            // Interact with inner frame element
            driver.findElement(By.id("username")).sendKeys("Admin");

            // Go to outer frame
            driver.switchTo().parentFrame();

            // Interact with outer frame element
            driver.findElement(By.id("outerButton")).click();

            // Return to main page
            driver.switchTo().defaultContent();

    - Handling Frames with Explicit Wait
        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("paymentFrame")));
        driver.findElement(By.id("cardNumber")).sendKeys("1234");

    - Important Interview Questions
        Question	                                                     Answer
        How do you switch to a frame?               	            driver.switchTo().frame()
        How do you exit a frame?	                                defaultContent()
        How do you move one level up?               	            parentFrame()
        Can Selenium interact directly with iframe elements?       	No, switch into frame first
        Can frames be nested?	                                    Yes
        What happens if frame index is incorrect?	                NoSuchFrameException
        How to wait for a frame?	                                frameToBeAvailableAndSwitchToIt()
        Difference between frame and iframe?	                    Both embed another browsing context; iframe is the modern commonly used HTML element
                                                                    frame Deprecated in HTML5 but iframe Supported in HTML5

    - An iframe can be identified using ID, Name, XPath, CSS Selector, or Index.

 */

public class Selenium_7_Frame
{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/iframe");

        // 1. Switch using index
        driver.switchTo().frame(0);

        // driver.switchTo().frame("mce_0_ifr"); //Switch using name or id attribute

        // Interact inside frame
        WebElement editor = driver.findElement(By.id("tinymce")); // Switch using WebElement
        editor.clear();
        editor.click();
        editor.sendKeys("Hello Selenium Frame");

        // 2. Switch back to main page (Exit all frames)
        driver.switchTo().defaultContent();

        // 3. Find all iframes
        List<WebElement> frames = driver.findElements(By.tagName("iframe"));
        System.out.println("Total Frames: " + frames.size());

        // 4. Switch using WebElement
        WebElement frameElement = driver.findElement(By.id("mce_0_ifr"));
        driver.switchTo().frame(frameElement);
        System.out.println(driver.findElement(By.id("tinymce")).getText());

        // 5. Switch back to parent (Exit only inner frame)
        driver.switchTo().parentFrame();

       // driver.quit();

    }
}
