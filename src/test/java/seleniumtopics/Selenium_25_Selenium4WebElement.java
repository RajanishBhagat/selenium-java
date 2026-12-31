package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
   - Selenium 4 WebElement New Methods
   - Selenium 4 introduced several new methods on the WebElement interface
     that expose more detailed DOM information and accessibility properties.

   ─── New methods in Selenium 4 ───────────────────────────────────────────────
        Method                   Return    Description
        getDomAttribute(name)    String    Reads the initial HTML attribute value as defined in source
        getDomProperty(name)     String    Reads the LIVE DOM property value (reflects current state)
        getAriaRole()            String    Returns the computed ARIA role of the element
        getAccessibleName()      String    Returns the computed accessible name used by screen readers
        getRect()                Rectangle Returns x, y, width, height in one call

   ─── getDomAttribute() vs getDomProperty() vs getAttribute() ─────────────────
        Scenario                              getDomAttribute()   getDomProperty()   getAttribute()
        HTML:  <input value="initial">
        After: input.sendKeys("typed")
          → returns                           "initial"           "typed"            "typed"

        - getDomAttribute() reflects the ORIGINAL HTML source value (never changes at runtime).
        - getDomProperty()  reflects the LIVE DOM property (changes as the user types).
        - getAttribute()    checks the property first; falls back to attribute (legacy behavior).

   ─── getAriaRole() and getAccessibleName() ────────────────────────────────────
        - getAriaRole()       Returns the WAI-ARIA role computed by the browser.
        - getAccessibleName() Returns the name announced by screen readers (from label, aria-label, etc.).
        - These methods are useful for accessibility testing.

   ─── getRect() ───────────────────────────────────────────────────────────────
        - Returns a Rectangle with x, y, width, height in one call.
        - Equivalent to calling getLocation() + getSize() separately.

   - Interview Questions:
        Q: What is the difference between getDomAttribute() and getDomProperty()?
        A: getDomAttribute() reads the original HTML attribute value and never changes.
           getDomProperty() reads the live JavaScript property, which changes as the
           user interacts with the page (e.g. typing into an input).

        Q: When would you use getDomProperty("value") over getAttribute("value")?
        A: Use getDomProperty("value") when you want the CURRENT value typed
           into an input at runtime, not the original default value from HTML.

        Q: What does getAriaRole() return for a <button> element?
        A: "button" — the computed ARIA role.

        Q: What is getAccessibleName() used for?
        A: It returns the name announced by screen readers, used for accessibility
           testing without needing an external tool like axe-core.

        Q: What does getRect() return?
        A: A Rectangle object with x, y (top-left coordinates), width and height.
 */
public class Selenium_25_Selenium4WebElement {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        System.out.println("=== Selenium 4 — New WebElement Methods ===\n");

        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton   = driver.findElement(By.cssSelector("button.radius"));
        WebElement usernameLabel = driver.findElement(By.xpath("//label[@for='username']"));

        // ══════════════════════════════════════════════════════════
        //  1. getDomAttribute() vs getDomProperty() vs getAttribute()
        // ══════════════════════════════════════════════════════════
        System.out.println("1. getDomAttribute() vs getDomProperty() vs getAttribute()\n");

        // Before typing — all three return the same thing (or null for value)
        System.out.println("   --- Before sendKeys ---");
        System.out.println("   getDomAttribute('value')  : " + usernameField.getDomAttribute("value"));  // null (no default)
        System.out.println("   getDomProperty('value')   : " + usernameField.getDomProperty("value"));   // "" (empty string)
        System.out.println("   getAttribute('value')     : " + usernameField.getAttribute("value"));      // ""

        // After typing — only getDomProperty() reflects the typed value
        usernameField.sendKeys("tomsmith");
        System.out.println("\n   --- After sendKeys('tomsmith') ---");
        System.out.println("   getDomAttribute('value')  : " + usernameField.getDomAttribute("value"));  // null (HTML unchanged)
        System.out.println("   getDomProperty('value')   : " + usernameField.getDomProperty("value"));   // "tomsmith" (live)
        System.out.println("   getAttribute('value')     : " + usernameField.getAttribute("value"));      // "tomsmith" (checks property first)

        System.out.println("\n   KEY DIFFERENCE:");
        System.out.println("   getDomAttribute() = original HTML value  (never changes at runtime)");
        System.out.println("   getDomProperty()  = live JS property     (reflects current state)");

        // Other attribute examples
        System.out.println("\n   getDomAttribute('type')   : " + usernameField.getDomAttribute("type"));
        System.out.println("   getDomAttribute('id')     : " + usernameField.getDomAttribute("id"));
        System.out.println("   getDomAttribute('name')   : " + usernameField.getDomAttribute("name"));

        // Boolean DOM properties
        System.out.println("   getDomProperty('disabled'): " + usernameField.getDomProperty("disabled"));
        System.out.println("   getDomProperty('readOnly'): " + usernameField.getDomProperty("readOnly"));

        // ══════════════════════════════════════════════════════════
        //  2. getAriaRole()
        // ══════════════════════════════════════════════════════════
        System.out.println("\n2. getAriaRole()\n");

        System.out.println("   usernameField role : " + usernameField.getAriaRole());    // "textbox"
        System.out.println("   passwordField role : " + passwordField.getAriaRole());    // "textbox"
        System.out.println("   loginButton role   : " + loginButton.getAriaRole());      // "button"
        System.out.println("   usernameLabel role : " + usernameLabel.getAriaRole());    // (varies)

        WebElement heading = driver.findElement(By.tagName("h2"));
        System.out.println("   h2 heading role    : " + heading.getAriaRole());          // "heading"

        WebElement formElement = driver.findElement(By.id("login"));
        System.out.println("   form role          : " + formElement.getAriaRole());

        // ══════════════════════════════════════════════════════════
        //  3. getAccessibleName()
        // ══════════════════════════════════════════════════════════
        System.out.println("\n3. getAccessibleName()\n");

        // getAccessibleName() returns the name announced by screen readers
        // For a button, it's the visible text. For an input, it's the associated label.
        System.out.println("   loginButton accessible name  : " + loginButton.getAccessibleName());
        System.out.println("   usernameField accessible name: " + usernameField.getAccessibleName());
        System.out.println("   passwordField accessible name: " + passwordField.getAccessibleName());
        System.out.println("   heading accessible name      : " + heading.getAccessibleName());

        // ══════════════════════════════════════════════════════════
        //  4. getRect() — position + size in one call
        // ══════════════════════════════════════════════════════════
        System.out.println("\n4. getRect()\n");

        Rectangle usernameRect = usernameField.getRect();
        System.out.println("   usernameField rect:");
        System.out.println("     x       : " + usernameRect.getX());
        System.out.println("     y       : " + usernameRect.getY());
        System.out.println("     width   : " + usernameRect.getWidth());
        System.out.println("     height  : " + usernameRect.getHeight());

        Rectangle buttonRect = loginButton.getRect();
        System.out.println("   loginButton rect:");
        System.out.println("     x       : " + buttonRect.getX());
        System.out.println("     y       : " + buttonRect.getY());
        System.out.println("     width   : " + buttonRect.getWidth());
        System.out.println("     height  : " + buttonRect.getHeight());

        // ══════════════════════════════════════════════════════════
        //  5. Practical use — Read-only input detection
        // ══════════════════════════════════════════════════════════
        System.out.println("\n5. Practical: Detect read-only input\n");

        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement numInput = driver.findElement(By.tagName("input"));

        String readOnly = numInput.getDomAttribute("readonly");
        System.out.println("   readonly attribute : " + readOnly);
        System.out.println("   Is read-only       : " + (readOnly != null));

        numInput.sendKeys("123");
        System.out.println("   After typing '123': " + numInput.getDomProperty("value"));

        driver.quit();
    }
}
