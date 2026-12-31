package seleniumtopics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/*
   - Explicit Wait in Selenium (WebDriverWait + ExpectedConditions)
   - Explicit Wait pauses execution ONLY until a SPECIFIC CONDITION is met
     or the timeout expires.
   - Unlike Implicit Wait (global), Explicit Wait is targeted at a single condition.

   - Syntax:
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id")));

   - WebDriverWait important options:
        new WebDriverWait(driver, Duration.ofSeconds(N))   Set timeout
        wait.withMessage("custom msg")                     Set failure message
        wait.pollingEvery(Duration.ofMillis(500))          Change polling interval (default 500ms)
        wait.ignoring(SomeException.class)                 Ignore specific exceptions during polling

   - Complete ExpectedConditions reference:
        Condition                               What it waits for
        visibilityOfElementLocated(By)      Element is present AND visible (not hidden)
        presenceOfElementLocated(By)        Element is present in DOM (may be hidden)
        elementToBeClickable(By/element)    Element is visible AND enabled
        alertIsPresent()                    A JavaScript alert is open
        titleIs(text)                       Page title exactly equals text
        invisibilityOfElementLocated(By)    Element is hidden or removed from DOM
        textToBePresentInElementLocated()   Element contains specific text
        titleContains(text)                 Page title contains text
        urlContains(text)                   Current URL contains text
        urlToBe(url)                        Current URL exactly equals url
        frameToBeAvailableAndSwitchToIt()   Frame is ready AND switches into it
        numberOfWindowsToBe(n)              Exactly n windows are open
        stalenessOf(element)                Element is removed from DOM (becomes stale)
        attributeToBe(By, attr, value)      Element attribute equals specific value
        attributeContains(By, attr, text)   Element attribute contains specific text
        elementToBeSelected(element)        Checkbox/radio is selected
        presenceOfAllElementsLocatedBy(By)  All matching elements are present in DOM

   - Implicit vs Explicit vs Fluent Wait:
        Feature           Implicit Wait        Explicit Wait          Fluent Wait
        Scope             Global               Per condition          Per condition
        Condition-based   No                   Yes                    Yes
        Polling control   No                   Default 500ms          Configurable
        Ignore exceptions No                   Limited                Yes

   - Interview Questions:
        Q: What is Explicit Wait in Selenium?
        A: WebDriverWait polls a specific condition until it is true or the timeout
           expires. Unlike Implicit Wait (global), it targets a specific element/condition.

        Q: What is the default polling interval for WebDriverWait?
        A: 500 milliseconds.

        Q: What exception does Explicit Wait throw on timeout?
        A: TimeoutException.

        Q: Can you use Implicit and Explicit Wait together?
        A: Yes, but it is NOT recommended. Combining them can cause unpredictable
           wait times because they interact with each other.

        Q: Which ExpectedCondition should you use for a button that may be loading?
        A: elementToBeClickable() — it checks both visibility AND enabled state.
 */
public class Selenium_5_ExplicitWait {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ══════════════════════════════════════════════════════════
        //  1. visibilityOfElementLocated
        //     Waits until the element is in DOM AND visible (not hidden)
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. visibilityOfElementLocated ===");
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        driver.findElement(By.cssSelector("#start button")).click();

        WebElement finishElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );
        System.out.println("Text visible: " + finishElement.getText()); // Hello World!

        // ══════════════════════════════════════════════════════════
        //  2. presenceOfElementLocated
        //     Waits until the element exists in DOM (may still be hidden)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. presenceOfElementLocated ===");
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        driver.findElement(By.cssSelector("#start button")).click();

        WebElement presentElement = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("finish"))
        );
        System.out.println("Element present in DOM: " + (presentElement != null));

        // ══════════════════════════════════════════════════════════
        //  3. elementToBeClickable
        //     Waits until the element is visible AND enabled
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 3. elementToBeClickable ===");
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        // Enable the input field (it starts disabled)
        driver.findElement(By.cssSelector("#input-example button")).click();

        WebElement enabledInput = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("#input-example input"))
        );
        enabledInput.sendKeys("Now I can type!");
        System.out.println("Input clickable, typed: " + enabledInput.getAttribute("value"));

        // ══════════════════════════════════════════════════════════
        //  4. invisibilityOfElementLocated
        //     Waits until element is hidden OR removed from DOM
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 4. invisibilityOfElementLocated ===");
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        // The checkbox starts visible — click Remove to make it disappear
        WebElement checkbox = driver.findElement(By.cssSelector("#checkbox-example input"));
        System.out.println("Checkbox visible before remove: " + checkbox.isDisplayed());

        driver.findElement(By.cssSelector("#checkbox-example button")).click();

        boolean isInvisible = wait.until(
            ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#checkbox-example input"))
        );
        System.out.println("Checkbox invisible after remove: " + isInvisible); // true

        // ══════════════════════════════════════════════════════════
        //  5. textToBePresentInElementLocated
        //     Waits until the element contains specific text
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 5. textToBePresentInElementLocated ===");
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        driver.findElement(By.cssSelector("#checkbox-example button")).click();

        boolean textPresent = wait.until(
            ExpectedConditions.textToBePresentInElementLocated(By.id("message"), "It's gone!")
        );
        System.out.println("'It's gone!' appeared: " + textPresent);

        String messageText = driver.findElement(By.id("message")).getText();
        System.out.println("Message text: " + messageText);

        // ══════════════════════════════════════════════════════════
        //  6. titleContains
        //     Waits until the page title contains the given text
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 6. titleContains ===");
        driver.get("https://the-internet.herokuapp.com/");

        boolean titleMatches = wait.until(
            ExpectedConditions.titleContains("The Internet")
        );
        System.out.println("Title contains 'The Internet': " + titleMatches);
        System.out.println("Actual title: " + driver.getTitle());

        // ══════════════════════════════════════════════════════════
        //  7. urlContains / urlToBe
        //     Waits until the URL contains or exactly equals a string
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 7. urlContains / urlToBe ===");
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();

        wait.until(ExpectedConditions.urlContains("/secure"));
        System.out.println("urlContains('/secure'): true");
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // ══════════════════════════════════════════════════════════
        //  8. alertIsPresent
        //     Waits until a JavaScript alert dialog is open
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 8. alertIsPresent ===");
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Alert text: " + alert.getText());
        alert.accept();
        System.out.println("Alert accepted.");

        // ══════════════════════════════════════════════════════════
        //  9. frameToBeAvailableAndSwitchToIt
        //     Waits for the frame to load AND switches into it in one step
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 9. frameToBeAvailableAndSwitchToIt ===");
        driver.get("https://the-internet.herokuapp.com/iframe");

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));

        WebElement editorBody = driver.findElement(By.id("tinymce"));
        editorBody.clear();
        editorBody.sendKeys("Typed inside the iframe using Explicit Wait!");
        System.out.println("Typed inside iframe: " + editorBody.getText());

        driver.switchTo().defaultContent();

        // ══════════════════════════════════════════════════════════
        //  10. presenceOfAllElementsLocatedBy
        //      Waits until ALL matching elements are present in DOM
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 10. presenceOfAllElementsLocatedBy ===");
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("input[type='checkbox']")
            )
        );
        System.out.println("All checkboxes present: " + checkboxes.size());

        // ══════════════════════════════════════════════════════════
        //  11. attributeToBe
        //      Waits until an element's attribute equals a specific value
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 11. attributeToBe ===");
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        driver.findElement(By.cssSelector("#input-example button")).click();

        boolean attrMatch = wait.until(
            ExpectedConditions.attributeToBe(
                By.cssSelector("#input-example input"), "disabled", null
            )
        );
        // Note: when "disabled" attribute is removed, getDomAttribute returns null
        System.out.println("'disabled' attribute removed (null): " + attrMatch);

        // ══════════════════════════════════════════════════════════
        //  12. wait.withMessage() — custom failure message
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 12. wait.withMessage() ===");
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        driver.findElement(By.cssSelector("#start button")).click();

        WebDriverWait waitWithMsg = new WebDriverWait(driver, Duration.ofSeconds(15));
        waitWithMsg.withMessage("Finish element did not appear within 15 seconds!");

        WebElement finishMsg = waitWithMsg.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );
        System.out.println("Custom message wait result: " + finishMsg.getText());

        driver.quit();
    }
}
