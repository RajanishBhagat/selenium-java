package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;

/*
   - Selenium 4 — Scroll using Actions API (Wheel Input)
   - Selenium 4 introduced native scrolling via the Actions API using WheelInput.
   - This is different from JavaScript scrolling (window.scrollBy / scrollTo).

   - Actions Scroll Methods:
        Method                                   Purpose
        scrollToElement(element)             Scroll until element is in the viewport
        scrollByAmount(deltaX, deltaY)       Scroll by X/Y pixels from current position
        scrollFromOrigin(origin, x, y)       Scroll from a specific origin point

   - WheelInput.ScrollOrigin:
        ScrollOrigin.fromViewport()              Origin = top-left corner of the viewport
        ScrollOrigin.fromViewport(x, y)          Origin = offset from top-left of viewport
        ScrollOrigin.fromElement(element)        Origin = centre of the given element
        ScrollOrigin.fromElement(element, x, y)  Origin = offset from element centre

   - JS scroll vs Actions scroll:
        JS scroll (window.scrollBy)        — Works everywhere, bypasses browser events
        Actions scroll (scrollByAmount)    — Fires real browser wheel events (Selenium 4)

   - Interview Questions:
        Q: What are the new scroll methods in Selenium 4?
        A: scrollToElement(element), scrollByAmount(x, y), scrollFromOrigin(origin, x, y)
           are added to the Actions class using the WheelInput mechanism.

        Q: Difference between JS scrolling and Actions scrolling?
        A: JS scrolling (executeScript) directly moves the scroll position without
           firing browser wheel events. Actions scrolling fires real wheel events,
           which is more realistic user simulation.

        Q: What is WheelInput.ScrollOrigin?
        A: It defines the starting point of the scroll — either from the viewport
           top-left or from the centre of a given element.
 */
public class Selenium_9_ActionsScroll {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);

        // ══════════════════════════════════════════════════════════
        //  1. scrollToElement — scroll until element is visible
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. scrollToElement ===\n");
        driver.get("https://the-internet.herokuapp.com/large");

        // Footer is at the bottom of the page — not in viewport initially
        WebElement footer = driver.findElement(By.id("page-footer"));
        System.out.println("Footer visible before scroll: " + footer.isDisplayed());

        actions.scrollToElement(footer).perform();
        Thread.sleep(1000);
        System.out.println("Footer visible after scrollToElement: " + footer.isDisplayed());
        System.out.println("Footer text: " + footer.getText().trim());

        // ══════════════════════════════════════════════════════════
        //  2. scrollByAmount — scroll by X/Y pixels
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. scrollByAmount ===\n");
        driver.get("https://the-internet.herokuapp.com/large");

        // Scroll down 500 pixels
        actions.scrollByAmount(0, 500).perform();
        Thread.sleep(500);
        Long scrollY = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("return window.pageYOffset;");
        System.out.println("After scrollByAmount(0, 500) → pageYOffset: " + scrollY);

        // Scroll down another 300 pixels
        actions.scrollByAmount(0, 300).perform();
        Thread.sleep(500);
        scrollY = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("return window.pageYOffset;");
        System.out.println("After scrollByAmount(0, 300) → pageYOffset: " + scrollY);

        // Scroll back to top
        actions.scrollByAmount(0, -10000).perform();
        Thread.sleep(500);
        scrollY = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("return window.pageYOffset;");
        System.out.println("After scroll to top → pageYOffset: " + scrollY);

        // ══════════════════════════════════════════════════════════
        //  3. scrollFromOrigin — from viewport origin
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 3. scrollFromOrigin (viewport) ===\n");
        driver.get("https://the-internet.herokuapp.com/large");

        // Scroll 400px down starting from the viewport top-left corner
        WheelInput.ScrollOrigin fromViewport = WheelInput.ScrollOrigin.fromViewport();
        actions.scrollFromOrigin(fromViewport, 0, 400).perform();
        Thread.sleep(500);
        scrollY = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("return window.pageYOffset;");
        System.out.println("scrollFromOrigin(viewport, 0, 400) → pageYOffset: " + scrollY);

        // Scroll from a specific viewport offset (200, 300) → down 500px
        WheelInput.ScrollOrigin fromViewportOffset = WheelInput.ScrollOrigin.fromViewport(200, 300);
        actions.scrollFromOrigin(fromViewportOffset, 0, 500).perform();
        Thread.sleep(500);

        // ══════════════════════════════════════════════════════════
        //  4. scrollFromOrigin — from element origin
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 4. scrollFromOrigin (element) ===\n");
        driver.get("https://the-internet.herokuapp.com/large");

        // Scroll into view first, then scroll from that element's position
        WebElement midElement = driver.findElement(By.cssSelector("div.large-4:nth-child(5)"));
        actions.scrollToElement(midElement).perform();
        Thread.sleep(500);

        // Now scroll 300px more from the element's centre
        WheelInput.ScrollOrigin fromElement = WheelInput.ScrollOrigin.fromElement(midElement);
        actions.scrollFromOrigin(fromElement, 0, 300).perform();
        Thread.sleep(500);
        scrollY = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("return window.pageYOffset;");
        System.out.println("scrollFromOrigin(element, 0, 300) → pageYOffset: " + scrollY);

        // ══════════════════════════════════════════════════════════
        //  5. Scroll on infinite scroll page
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 5. Scroll on Infinite Scroll page ===\n");
        driver.get("https://the-internet.herokuapp.com/infinite_scroll");

        int initialCount = driver.findElements(By.cssSelector(".jscroll-added")).size();
        System.out.println("Initial items: " + initialCount);

        // Scroll to bottom 3 times to load more content
        for (int i = 1; i <= 3; i++) {
            int countBefore = driver.findElements(By.cssSelector(".jscroll-added")).size();
            actions.scrollByAmount(0, 1000).perform();
            Thread.sleep(1500);
            int countAfter = driver.findElements(By.cssSelector(".jscroll-added")).size();
            System.out.println("Scroll " + i + ": items loaded " + countBefore + " → " + countAfter);
        }

        driver.quit();
    }
}
