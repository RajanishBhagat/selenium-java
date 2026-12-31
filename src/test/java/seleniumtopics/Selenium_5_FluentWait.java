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
public class Selenium_5_FluentWait {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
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
