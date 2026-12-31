package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

/*
   - Radio Buttons in Selenium
   - A radio button is an <input type="radio"> element.
   - Only ONE option in a radio group can be selected at a time.
   - Selecting a new radio button automatically deselects the previously selected one.
   - Use isSelected() to check the state and click() to select.

   - Important commands:
        Command                                        Purpose
        isSelected()                               Returns true if the radio button is selected
        click()                                    Selects the radio button
        isEnabled()                                Returns true if the radio button can be clicked
        findElements(By.cssSelector(...))          Find all radio buttons in a group
        getAttribute("value")                      Get the value attribute of the radio button

   - Safe selection pattern:
        if (!radio.isSelected()) { radio.click(); }   // select only if not already selected

   - Unlike checkboxes, you should NOT click a selected radio button to unselect it.
     Clicking a selected radio button in some browsers has no effect or toggles it off.

   - Interview Questions:
        Q: How do radio buttons differ from checkboxes in Selenium?
        A: Radio buttons allow only ONE selection within a group; selecting one
           automatically deselects others. Checkboxes allow multiple independent selections.

        Q: How do you select a specific radio button by value?
        A: Use XPath: //input[@type='radio'][@value='targetValue']
           Or loop through findElements and check getAttribute("value").

        Q: Can you deselect a radio button in Selenium?
        A: No. Radio buttons cannot be directly deselected by clicking.
           Selecting another button in the group will deselect the current one.

        Q: How do you find all radio buttons in a group?
        A: driver.findElements(By.cssSelector("input[type='radio'][name='groupName']"))
 */
public class Selenium_18_RadioButtons {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // The-internet.herokuapp.com has a Radio Buttons page
        driver.get("https://the-internet.herokuapp.com/radiobuttons");

        System.out.println("=== Radio Buttons Demo ===\n");
        System.out.println("URL: " + driver.getCurrentUrl());

        // ── 1. Find all radio buttons on the page ────────────────
        List<WebElement> radioButtons = driver.findElements( By.cssSelector("input[type='radio']"));
        System.out.println("Total radio buttons found: " + radioButtons.size());

        // ── 2. Print initial state of all radio buttons ───────────
        System.out.println("\nInitial state:");
        for (int i = 0; i < radioButtons.size(); i++) {
            WebElement rb = radioButtons.get(i);
            System.out.println("  radio[" + i + "]"
                + "  value="      + rb.getAttribute("value")
                + "  isSelected=" + rb.isSelected()
                + "  isEnabled="  + rb.isEnabled());
        }

        // ── 3. Select the FIRST enabled radio button ─────────────
        System.out.println("\nSelecting first enabled radio button:");
        for (WebElement rb : radioButtons) {
            if (rb.isEnabled() && !rb.isSelected()) {
                rb.click();
                System.out.println("  Selected: value=" + rb.getAttribute("value"));
                break;
            }
        }

        // ── 4. Verify selection ───────────────────────────────────
        System.out.println("\nState after first selection:");
        radioButtons = driver.findElements(By.cssSelector("input[type='radio']"));
        for (int i = 0; i < radioButtons.size(); i++) {
            System.out.println("  radio[" + i + "]"
                + "  value="      + radioButtons.get(i).getAttribute("value")
                + "  isSelected=" + radioButtons.get(i).isSelected());
        }

        // ── 5. Select radio button by specific VALUE ──────────────
        System.out.println("\nSelect radio button by value:");
        radioButtons = driver.findElements(By.cssSelector("input[type='radio']"));
        if (radioButtons.size() >= 2) {
            // Select the second radio button
            WebElement secondRadio = radioButtons.get(1);
            if (secondRadio.isEnabled()) {
                secondRadio.click();
                System.out.println("  Clicked radio[1] value=" + secondRadio.getAttribute("value"));
            }
        }

        // ── 6. Find selected radio button ─────────────────────────
        System.out.println("\nCurrently selected radio button:");
        radioButtons = driver.findElements(By.cssSelector("input[type='radio']"));
        WebElement selected = radioButtons.stream()
            .filter(WebElement::isSelected)
            .findFirst()
            .orElse(null);

        if (selected != null) {
            System.out.println("  value=" + selected.getAttribute("value"));
        } else {
            System.out.println("  None selected.");
        }

        // ── 7. Select radio by XPath with value attribute ─────────
        System.out.println("\nSelect radio button by XPath value:");
        List<WebElement> allRadios = driver.findElements(By.cssSelector("input[type='radio']"));
        if (!allRadios.isEmpty()) {
            String targetValue = allRadios.get(0).getAttribute("value");
            try {
                WebElement byValue = driver.findElement(
                    By.xpath("//input[@type='radio'][@value='" + targetValue + "']")
                );
                if (!byValue.isSelected()) byValue.click();
                System.out.println("  Selected by XPath: value=" + byValue.getAttribute("value")
                    + "  isSelected=" + byValue.isSelected());
            } catch (Exception e) {
                System.out.println("  (Could not find by value: " + e.getMessage() + ")");
            }
        }

        // ── 8. Count selected vs total ────────────────────────────
        System.out.println("\nSummary:");
        radioButtons = driver.findElements(By.cssSelector("input[type='radio']"));
        long selectedCount = radioButtons.stream().filter(WebElement::isSelected).count();
        System.out.println("  Total radio buttons : " + radioButtons.size());
        System.out.println("  Selected count      : " + selectedCount);  // always 0 or 1

        driver.quit();
    }
}
