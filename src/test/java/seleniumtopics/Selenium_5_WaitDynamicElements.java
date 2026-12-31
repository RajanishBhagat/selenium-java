package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.NoSuchElementException;

/*
   - Dynamic Elements and StaleElementReferenceException
   - Dynamic elements are elements that appear, disappear, or change in the DOM
     after the page initially loads — driven by JavaScript or AJAX.

   ─── What is StaleElementReferenceException? ─────────────────────────────────
   - Thrown when you hold a WebElement reference but the element has been
     REMOVED from the DOM or the page has been refreshed/navigated.
   - The reference becomes "stale" — it no longer points to a live DOM node.

   - When does it occur?
        1. Page refresh or navigation after element was located.
        2. AJAX/JavaScript replaces or rebuilds a part of the DOM.
        3. The element was removed and then re-added to the DOM.
        4. Single-page app route change re-renders the component.

   ─── stalenessOf() ────────────────────────────────────────────────────────────
   - ExpectedConditions.stalenessOf(element) waits until the element's DOM
     reference becomes stale (i.e. the element has been removed or replaced).
   - Use it to confirm that a DOM update has completed before re-locating.

   ─── Fix patterns ─────────────────────────────────────────────────────────────
        Pattern 1 — Re-locate after the DOM updates:
            driver.findElement(By.id("btn")).click();
            wait.until(ExpectedConditions.stalenessOf(oldElement));
            WebElement fresh = driver.findElement(By.id("btn")); // re-locate

        Pattern 2 — Retry on StaleElementReferenceException:
            for (int i = 0; i < 3; i++) {
                try {
                    driver.findElement(By.id("btn")).click();
                    break;
                } catch (StaleElementReferenceException e)
                {
                  retry
                }


            }

        Pattern 3 — Always find fresh (never store long-lived WebElement):
             BAD:  WebElement el = driver.findElement(...)  // stored and reused
             GOOD: driver.findElement(By.id("btn")).click() // find and use in one step

   - Interview Questions:
        Q: What is StaleElementReferenceException?
        A: Thrown when the WebElement reference is no longer attached to the
           current DOM. The element was removed, replaced or the page was refreshed.

        Q: How do you fix StaleElementReferenceException?
        A: Re-locate the element after the DOM update. Use wait.until(stalenessOf(el))
           to confirm the old element is gone, then findElement() again.

        Q: What is the difference between dynamic_loading/1 and /2?
        A: /1 — element is hidden in the DOM from the start; it becomes visible after loading.
           /2 — element does not exist in the DOM; it is added after loading.
           visibilityOfElementLocated() works for both.
           presenceOfElementLocated() would pass too early for /1 (element already in DOM).

        Q: Why should you NOT store WebElement references long-term?
        A: If the DOM changes (page refresh, AJAX update), the stored reference
           becomes stale. Always find elements immediately before using them.
 */
public class Selenium_5_WaitDynamicElements {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ══════════════════════════════════════════════════════════
        //  Scenario 1: Dynamic Loading /1
        //  Element IS in the DOM from the start (hidden) — becomes visible after load
        // ══════════════════════════════════════════════════════════
        System.out.println("=== Scenario 1: Dynamic Loading /1 (hidden → visible) ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        driver.findElement(By.cssSelector("#start button")).click();
        System.out.println("Clicked Start. Waiting for finish message...");

        // visibilityOfElementLocated waits for the element to become visible
        WebElement finish = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );
        System.out.println("Finish text: " + finish.getText()); // Hello World!

        // ══════════════════════════════════════════════════════════
        //  Scenario 2: Dynamic Loading /2
        //  Element is NOT in the DOM — it is ADDED after loading completes
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 2: Dynamic Loading /2 (added to DOM) ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        driver.findElement(By.cssSelector("#start button")).click();
        System.out.println("Clicked Start. Waiting for element to appear in DOM...");

        WebElement finish2 = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );
        System.out.println("Finish text: " + finish2.getText()); // Hello World!

        // ══════════════════════════════════════════════════════════
        //  Scenario 3: StaleElementReferenceException — intentionally triggered
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 3: StaleElementReferenceException ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        // Locate the checkbox BEFORE it is removed
        WebElement checkbox = driver.findElement(By.cssSelector("#checkbox-example input"));
        System.out.println("Checkbox located. isDisplayed: " + checkbox.isDisplayed());

        // Remove the checkbox from the DOM
        driver.findElement(By.cssSelector("#checkbox-example button")).click();
        System.out.println("Remove button clicked — checkbox being removed from DOM...");

        // Wait until the old reference becomes stale (confirms DOM update completed)
        wait.until(ExpectedConditions.stalenessOf(checkbox));
        System.out.println("stalenessOf() = true → checkbox removed from DOM.");

        // Now try to use the STALE reference — this will throw StaleElementReferenceException
        try {
            checkbox.isDisplayed(); // using old stale reference
        } catch (StaleElementReferenceException e) {
            System.out.println("Caught StaleElementReferenceException: " + e.getMessage().split("\n")[0]);
        }

        // Verify the message
        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );
        System.out.println("Message after removal: " + message.getText()); // It's gone!

        // ══════════════════════════════════════════════════════════
        //  Scenario 4: Re-locate element after DOM update (fix pattern)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 4: Re-locate after DOM update (fix) ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        // Add the checkbox back
        driver.findElement(By.cssSelector("#checkbox-example button")).click();

        // Wait for the checkbox to re-appear in the DOM
        WebElement freshCheckbox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#checkbox-example input"))
        );
        System.out.println("Checkbox re-located after DOM update.");
        System.out.println("Fresh checkbox isDisplayed: " + freshCheckbox.isDisplayed());
        System.out.println("Fresh checkbox isSelected : " + freshCheckbox.isSelected());

        // ══════════════════════════════════════════════════════════
        //  Scenario 5: Retry on StaleElementReferenceException
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 5: Retry on StaleElementReferenceException ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        int MAX_RETRIES = 3;
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                // Always find fresh — do not reuse stored reference
                WebElement btn = driver.findElement(By.cssSelector("#checkbox-example button"));
                btn.click();
                System.out.println("Attempt " + attempt + ": Button clicked successfully.");
                break; // success — exit retry loop
            } catch (StaleElementReferenceException e) {
                System.out.println("Attempt " + attempt + ": StaleElementReferenceException caught. Retrying...");
                if (attempt == MAX_RETRIES) throw e; // re-throw if all retries exhausted
            }
        }

        // ══════════════════════════════════════════════════════════
        //  Scenario 6: Dynamic Controls — enable/disable element
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 6: Dynamic Controls — enable/disable ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        WebElement input = driver.findElement(By.cssSelector("#input-example input"));
        System.out.println("Input enabled before toggle: " + input.isEnabled()); // false

        // Click Enable button
        driver.findElement(By.cssSelector("#input-example button")).click();

        // Wait for the input to become clickable (visible + enabled)
        WebElement enabledInput = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("#input-example input"))
        );
        System.out.println("Input enabled after toggle : " + enabledInput.isEnabled()); // true
        enabledInput.sendKeys("Dynamic enable works!");

        WebElement enableMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );
        System.out.println("Message: " + enableMessage.getText()); // It's enabled!

        // ══════════════════════════════════════════════════════════
        //  Scenario 7: Dynamic Content — re-read changing values
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 7: Dynamic Content — re-read after refresh ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_content");

        String textBefore = driver.findElement(By.cssSelector("#content .large-10")).getText();
        System.out.println("Text before refresh (first 60 chars): "
            + textBefore.substring(0, Math.min(60, textBefore.length())));

        driver.navigate().refresh();

        // After refresh, old WebElement reference is stale — always re-locate
        String textAfter = driver.findElement(
            By.cssSelector("#content .large-10")
        ).getText();
        System.out.println("Text after refresh (first 60 chars) : "
            + textAfter.substring(0, Math.min(60, textAfter.length())));
        System.out.println("Content changed after refresh        : " + !textBefore.equals(textAfter));

        // ══════════════════════════════════════════════════════════
        //  Scenario 8: FluentWait with StaleElementReferenceException ignored
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Scenario 8: FluentWait ignoring StaleElementReferenceException ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(15))
            .pollingEvery(Duration.ofMillis(500))
            .ignoring(StaleElementReferenceException.class)   // ignore stale exceptions
            .ignoring(NoSuchElementException.class);           // ignore not-found exceptions

        driver.findElement(By.cssSelector("#checkbox-example button")).click();

        // FluentWait re-tries the lambda every 500ms, ignoring stale references
        String msg = fluentWait.until(d -> {
            WebElement msgEl = d.findElement(By.id("message"));
            String text = msgEl.getText();
            return (text != null && !text.isEmpty()) ? text : null;
        });
        System.out.println("FluentWait message: " + msg);

        driver.quit();
    }
}
