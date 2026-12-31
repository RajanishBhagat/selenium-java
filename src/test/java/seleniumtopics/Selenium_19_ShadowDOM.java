package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

/*
   - Shadow DOM in Selenium 4
   - Shadow DOM is a browser standard that allows encapsulation of HTML, CSS and
     JavaScript inside a custom element. Elements inside a shadow root are NOT
     reachable with the standard driver.findElement() method.
   - Selenium 4 introduced getShadowRoot() to enter a shadow DOM.

   - Key concepts:
        Term             Description
        Shadow Host      The regular DOM element that owns the shadow root.
        Shadow Root      The root node of the encapsulated shadow DOM tree.
        Shadow Tree      All the DOM nodes inside the shadow root.
        Slot             A placeholder where light-DOM content is projected.
        Light DOM        The regular DOM content that is slotted into the shadow DOM.

   - Commands:
        WebElement host = driver.findElement(By.cssSelector("my-element"));
        SearchContext shadowRoot = host.getShadowRoot();
        WebElement inner = shadowRoot.findElement(By.cssSelector("p"));

   - IMPORTANT LIMITATIONS:
        1. Only CSS selectors work inside a shadow root — XPath is NOT supported.
        2. You cannot use driver.findElement() directly on shadow DOM elements.
        3. Each shadow host has its own independent shadow root.
        4. For nested shadow DOM, chain getShadowRoot() calls level by level.

   - Interview Questions:
        Q: How do you locate elements inside a Shadow DOM in Selenium 4?
        A: Find the shadow host element, call getShadowRoot() to get the shadow
           root (SearchContext), then use CSS selectors to find elements inside.

        Q: Why can't you use XPath inside a shadow root?
        A: Selenium's shadow root implementation only supports CSS selectors;
           XPath does not cross Shadow DOM boundaries.

        Q: What is the difference between shadow DOM and regular DOM?
        A: Regular DOM elements are globally accessible. Shadow DOM elements are
           encapsulated inside the shadow root and require getShadowRoot() to access.

        Q: What is a slot in Shadow DOM?
        A: A slot is a placeholder inside the shadow tree where light DOM content
           is projected/inserted.
 */
public class Selenium_19_ShadowDOM {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/shadowdom");

        System.out.println("=== Shadow DOM Demo ===\n");
        System.out.println("Page title: " + driver.getTitle());

        // ── 1. Find all shadow host elements on the page ──────────
        List<WebElement> shadowHosts = driver.findElements(By.cssSelector("my-paragraph"));
        System.out.println("Shadow host elements found: " + shadowHosts.size());

        // ── 2. Access the FIRST shadow root ───────────────────────
        WebElement host1       = shadowHosts.get(0);
        SearchContext shadow1  = host1.getShadowRoot();
        System.out.println("\n--- Shadow Root 1 ---");

        // Only CSS selectors work inside shadow root (no XPath)
        List<WebElement> allInShadow1 = shadow1.findElements(By.cssSelector("*"));
        System.out.println("All elements inside shadow root 1: " + allInShadow1.size());

        // Find slot elements inside shadow root 1
        List<WebElement> slots1 = shadow1.findElements(By.cssSelector("slot"));
        System.out.println("Slots found: " + slots1.size());
        slots1.forEach(slot ->
            System.out.println("  Slot name: " + slot.getAttribute("name"))
        );

        // ── 3. Access the SECOND shadow root ──────────────────────
        WebElement host2       = shadowHosts.get(1);
        SearchContext shadow2  = host2.getShadowRoot();
        System.out.println("\n--- Shadow Root 2 ---");

        List<WebElement> slots2 = shadow2.findElements(By.cssSelector("slot"));
        System.out.println("Slots found: " + slots2.size());
        slots2.forEach(slot ->
            System.out.println("  Slot name: " + slot.getAttribute("name"))
        );

        // ── 4. Read light DOM (slotted) content ───────────────────
        // Slotted content lives in the MAIN document, not inside the shadow root.
        // Query it from driver, not from shadowRoot.
        System.out.println("\n--- Slotted (Light DOM) Content ---");
        List<WebElement> slottedContent = driver.findElements(
            By.cssSelector("my-paragraph [slot]")
        );
        System.out.println("Slotted elements found: " + slottedContent.size());
        slottedContent.forEach(e ->
            System.out.println("  slot='" + e.getAttribute("slot") + "'  text='" + e.getText() + "'")
        );

        // ── 5. Loop all shadow hosts ───────────────────────────────
        System.out.println("\n--- All Shadow Hosts Summary ---");
        for (int i = 0; i < shadowHosts.size(); i++) {
            SearchContext shadow  = shadowHosts.get(i).getShadowRoot();
            List<WebElement> all = shadow.findElements(By.cssSelector("*"));
            System.out.println("Host " + (i + 1) + " → shadow children: " + all.size());
        }

        // ── 6. Find a specific element inside shadow root ─────────
        // Try to find the <p> tag inside shadow root 1
        System.out.println("\n--- Specific element inside Shadow Root ---");
        try {
            WebElement pTag = shadow1.findElement(By.cssSelector("p"));
            System.out.println("Found <p> tag: " + pTag.getText());
        } catch (Exception e) {
            System.out.println("No <p> directly in shadow root (content is in slots): " + e.getMessage());
        }

        driver.quit();
    }
}
