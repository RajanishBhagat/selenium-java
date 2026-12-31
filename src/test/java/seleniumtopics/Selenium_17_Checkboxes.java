package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

/*
   - Checkboxes in Selenium
   - A checkbox is an <input type="checkbox"> element.
   - Use isSelected() to check the current state.
   - Use click() to toggle — check if unchecked, uncheck if checked.

   - Important commands:
        Command                                   Purpose
        isSelected()                          Returns true if checkbox is ticked
        click()                               Toggles checkbox state
        findElements(By.cssSelector(...))     Finds all checkboxes on the page
        getAttribute("checked")               Returns "true" string or null

   - Safe check/uncheck pattern:
        if (!checkbox.isSelected()) { checkbox.click(); }   // check only if unchecked
        if (checkbox.isSelected())  { checkbox.click(); }   // uncheck only if checked

   - Interview Questions:
        Q: How do you check if a checkbox is selected in Selenium?
        A: Use isSelected() — returns true if the checkbox is ticked.

        Q: How do you select a checkbox in Selenium?
        A: Use click(). But first check isSelected() to avoid toggling an already-checked box:
           if (!checkbox.isSelected()) { checkbox.click(); }

        Q: What is the difference between isSelected() and getAttribute("checked")?
        A: isSelected() returns a boolean — the current live state.
           getAttribute("checked") returns "true" or null based on the HTML attribute
           (which reflects the initial state, not the current state after interaction).
           Prefer isSelected() for checking current runtime state.

        Q: How do you select all checkboxes on a page?
        A: Find all with findElements(By.cssSelector("input[type='checkbox']"))
           and click() each one that returns false for isSelected().
 */
public class Selenium_17_Checkboxes {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        System.out.println("=== Checkboxes Demo ===\n");
        System.out.println("URL: " + driver.getCurrentUrl());

        // ── 1. Find all checkboxes ────────────────────────────────
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        System.out.println("Total checkboxes found: " + checkboxes.size());

        // ── 2. Print initial state of each checkbox ───────────────
        System.out.println("\nInitial state:");
        for (int i = 0; i < checkboxes.size(); i++) {
            System.out.println("  checkbox[" + i + "] isSelected = " + checkboxes.get(i).isSelected());
        }

        // ── 3. Check all checkboxes (safe — only click if unchecked)
        System.out.println("\nChecking ALL checkboxes (safe pattern):");
        for (int i = 0; i < checkboxes.size(); i++) {
            WebElement cb = checkboxes.get(i);
            if (!cb.isSelected()) {
                cb.click();
                System.out.println("  checkbox[" + i + "] → clicked to CHECK");
            } else {
                System.out.println("  checkbox[" + i + "] → already checked, skipped");
            }
        }

        // ── 4. Verify all are now checked ─────────────────────────
        System.out.println("\nState after checking all:");
        // Re-locate to avoid stale reference
        checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (int i = 0; i < checkboxes.size(); i++) {
            System.out.println("  checkbox[" + i + "] isSelected = " + checkboxes.get(i).isSelected());
        }

        // ── 5. Uncheck all checkboxes ─────────────────────────────
        System.out.println("\nUnchecking ALL checkboxes:");
        checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (int i = 0; i < checkboxes.size(); i++) {
            WebElement cb = checkboxes.get(i);
            if (cb.isSelected()) {
                cb.click();
                System.out.println("  checkbox[" + i + "] → clicked to UNCHECK");
            } else {
                System.out.println("  checkbox[" + i + "] → already unchecked, skipped");
            }
        }

        // ── 6. Verify all unchecked ───────────────────────────────
        System.out.println("\nState after unchecking all:");
        checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (int i = 0; i < checkboxes.size(); i++) {
            System.out.println("  checkbox[" + i + "] isSelected = " + checkboxes.get(i).isSelected());
        }

        // ── 7. Select only the FIRST checkbox ─────────────────────
        System.out.println("\nSelect only checkbox[0]:");
        checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        WebElement firstCb = checkboxes.get(0);
        if (!firstCb.isSelected()) {
            firstCb.click();
        }
        System.out.println("  checkbox[0] isSelected = " + firstCb.isSelected());
        System.out.println("  checkbox[1] isSelected = " + checkboxes.get(1).isSelected());

        // ── 8. getAttribute("checked") comparison ─────────────────
        System.out.println("\ngetAttribute('checked') vs isSelected():");
        checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (int i = 0; i < checkboxes.size(); i++) {
            System.out.println("  checkbox[" + i + "]"
                + "  isSelected()=" + checkboxes.get(i).isSelected()
                + "  getAttribute('checked')=" + checkboxes.get(i).getAttribute("checked"));
        }
        System.out.println("  Note: isSelected() is more reliable for current runtime state.");

        driver.quit();
    }
}
