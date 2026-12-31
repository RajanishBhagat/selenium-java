package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

/*
   - Nested Frames in Selenium
   - Nested frames are iframes embedded inside other iframes.
   - You must switch into each frame level by level — you cannot jump directly
     from the main document into an inner frame.

   - Frame navigation commands:
        Command                             Purpose
        switchTo().frame(int index)     Switch by position (0-based)
        switchTo().frame(String name)   Switch by name or id attribute
        switchTo().frame(WebElement)    Switch by WebElement reference
        switchTo().parentFrame()        Move UP one frame level
        switchTo().defaultContent()     Return to the main HTML document

   - Page structure at /nested_frames:
        Main document
          └── frame-top   (top half)
                ├── frame-left
                ├── frame-middle
                └── frame-right
          └── frame-bottom (bottom half)

   - parentFrame() vs defaultContent():
        parentFrame()          Moves one level up (outer frame)
        defaultContent()       Jumps directly to the main document (all the way out)

   - Interview Questions:
        Q: How do you handle nested iframes?
        A: Switch into the outer frame first with switchTo().frame(), then switch
           into the inner frame. Use parentFrame() to go up one level.

        Q: What is the difference between parentFrame() and defaultContent()?
        A: parentFrame() moves up one frame; defaultContent() exits ALL frames
           and returns to the top-level HTML document.

        Q: What exception is thrown if you use a wrong frame name?
        A: NoSuchFrameException

        Q: Can you switch to an inner frame directly from the main document?
        A: No. You must switch level by level (outer frame first, then inner).
 */
public class Selenium_7_NestedFrames {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/nested_frames");

        System.out.println("=== Nested Frames Demo ===\n");

        // ── 1. Count top-level frames on the page ─────────────────
        List<WebElement> topFrames = driver.findElements(By.tagName("frame"));
        System.out.println("Top-level frames found: " + topFrames.size());

        // ── 2. Switch into frame-top ───────────────────────────────
        driver.switchTo().frame("frame-top");
        System.out.println("Switched to: frame-top");

        // ── 3. Switch into frame-left (inside frame-top) ──────────
        driver.switchTo().frame("frame-left");
        String leftContent = driver.findElement(By.tagName("body")).getText();
        System.out.println("frame-left content   : " + leftContent);

        // ── 4. Move up ONE level (back to frame-top) ──────────────
        driver.switchTo().parentFrame();
        System.out.println("parentFrame() -> back to frame-top");

        // ── 5. Switch into frame-middle ───────────────────────────
        driver.switchTo().frame("frame-middle");
        String middleContent = driver.findElement(By.id("content")).getText();
        System.out.println("frame-middle content : " + middleContent);

        // ── 6. Move up to frame-top ───────────────────────────────
        driver.switchTo().parentFrame();

        // ── 7. Switch into frame-right ────────────────────────────
        driver.switchTo().frame("frame-right");
        String rightContent = driver.findElement(By.tagName("body")).getText();
        System.out.println("frame-right content  : " + rightContent);

        // ── 8. Exit ALL frames at once → back to main document ─────
        driver.switchTo().defaultContent();
        System.out.println("defaultContent() -> back to main document");

        // ── 9. Switch directly to frame-bottom from main document ──
        driver.switchTo().frame("frame-bottom");
        String bottomContent = driver.findElement(By.tagName("body")).getText();
        System.out.println("frame-bottom content : " + bottomContent);

        // ── 10. Back to main document ─────────────────────────────
        driver.switchTo().defaultContent();
        System.out.println("\nAll frame operations complete.");
        System.out.println("Current page title   : " + driver.getTitle());

        // ── 11. Demonstrate switching by WebElement ───────────────
        System.out.println("\n--- Switching by WebElement ---");
        WebElement topFrameElement = driver.findElement(By.name("frame-top"));
        driver.switchTo().frame(topFrameElement);
        System.out.println("Switched to frame-top via WebElement");

        driver.switchTo().frame("frame-middle");
        System.out.println("frame-middle via nested switch: "
            + driver.findElement(By.id("content")).getText());

        driver.switchTo().defaultContent();

        driver.quit();
    }
}
