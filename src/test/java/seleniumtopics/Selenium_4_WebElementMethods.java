package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
   - WebElement Full Methods
   - WebElement is an INTERFACE in Selenium representing a single HTML element.
   - It provides methods to interact with and inspect DOM elements.

   - Complete WebElement method reference:
        Method                   Return Type    Purpose
        click()                  void           Click the element
        sendKeys(text)           void           Type text into the element
        clear()                  void           Clear text in input / textarea
        submit()                 void           Submit the form containing the element
        getText()                String         Get visible inner text
        getAttribute(name)       String         Get the value of an HTML attribute
        getCssValue(property)    String         Get a computed CSS property value
        getTagName()             String         Get the HTML tag name (e.g. "input", "button")
        getLocation()            Point          Get x,y position of the element on the page
        getSize()                Dimension      Get width and height of the element
        isDisplayed()            boolean        true if the element is visible
        isEnabled()              boolean        true if the element is interactive (not disabled)
        isSelected()             boolean        true if checkbox/radio/option is selected

   - Interview Questions:
        Q: What is the difference between getAttribute() and getText()?
        A: getText() returns the visible inner text of the element.
           getAttribute() returns the value of a specific HTML attribute (like "value", "class").

        Q: What does isEnabled() return for a disabled input?
        A: false. A disabled element is present in the DOM but cannot be interacted with.

        Q: What is the difference between isDisplayed() and isEnabled()?
        A: isDisplayed() checks visibility (not display:none/visibility:hidden).
           isEnabled() checks if the element can receive input (not disabled).

        Q: What does getCssValue() return?
        A: The computed CSS property value as a string (e.g. "16px" for font-size,
           "rgba(0,0,0,1)" for color). These are computed by the browser.

        Q: What does getLocation() return?
        A: A Point object with x (left) and y (top) pixel coordinates of the element
           relative to the top-left corner of the page.

        Q: What does getSize() return?
        A: A Dimension object with width and height in pixels.
 */
public class Selenium_4_WebElementMethods {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        System.out.println("=== WebElement Full Methods ===\n");

        // ── Locate elements ───────────────────────────────────────
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton   = driver.findElement(By.cssSelector("button.radius"));
        WebElement heading       = driver.findElement(By.tagName("h2"));

        // ── 1. getTagName() ───────────────────────────────────────
        System.out.println("1. getTagName()");
        System.out.println("   usernameField tag : " + usernameField.getTagName());   // input
        System.out.println("   loginButton tag   : " + loginButton.getTagName());     // button
        System.out.println("   heading tag       : " + heading.getTagName());         // h2

        // ── 2. getText() ──────────────────────────────────────────
        System.out.println("\n2. getText()");
        System.out.println("   loginButton text  : " + loginButton.getText());
        System.out.println("   heading text      : " + heading.getText());
        // Note: getText() returns "" for input fields — use getAttribute("value") instead

        // ── 3. getAttribute() ─────────────────────────────────────
        System.out.println("\n3. getAttribute()");
        System.out.println("   username type     : " + usernameField.getAttribute("type"));
        System.out.println("   username name     : " + usernameField.getAttribute("name"));
        usernameField.sendKeys("tomsmith");
        System.out.println("   username value    : " + usernameField.getAttribute("value"));
        System.out.println("   button class      : " + loginButton.getAttribute("class"));

        // ── 4. isDisplayed() ─────────────────────────────────────
        System.out.println("\n4. isDisplayed()");
        System.out.println("   usernameField displayed : " + usernameField.isDisplayed()); // true
        System.out.println("   loginButton displayed   : " + loginButton.isDisplayed());   // true

        // ── 5. isEnabled() ────────────────────────────────────────
        System.out.println("\n5. isEnabled()");
        System.out.println("   usernameField enabled : " + usernameField.isEnabled());  // true (can type)
        System.out.println("   loginButton enabled   : " + loginButton.isEnabled());    // true

        // Demonstrate isEnabled() on DISABLED element using Dynamic Controls page
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        WebElement disabledInput = driver.findElement(By.cssSelector("#input-example input"));
        System.out.println("   disabledInput enabled : " + disabledInput.isEnabled());  // false (disabled)

        // ── 6. isSelected() ───────────────────────────────────────
        System.out.println("\n6. isSelected()");
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        java.util.List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (int i = 0; i < checkboxes.size(); i++) {
            System.out.println("   checkbox[" + i + "] selected : " + checkboxes.get(i).isSelected());
        }
        // Note: isSelected() works on <input type="checkbox">, <input type="radio">, <option>

        // ── 7. getCssValue() ─────────────────────────────────────
        System.out.println("\n7. getCssValue()");
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement btn = driver.findElement(By.cssSelector("button.radius"));
        System.out.println("   button font-size    : " + btn.getCssValue("font-size"));
        System.out.println("   button color        : " + btn.getCssValue("color"));
        System.out.println("   button background   : " + btn.getCssValue("background-color"));
        System.out.println("   button border-radius: " + btn.getCssValue("border-radius"));

        WebElement userInput = driver.findElement(By.id("username"));
        System.out.println("   input font-family   : " + userInput.getCssValue("font-family"));

        // ── 8. getLocation() — x,y coordinates ───────────────────
        System.out.println("\n8. getLocation()");
        Point usernameLocation = userInput.getLocation();
        System.out.println("   username x          : " + usernameLocation.getX());
        System.out.println("   username y          : " + usernameLocation.getY());

        Point buttonLocation = btn.getLocation();
        System.out.println("   button x            : " + buttonLocation.getX());
        System.out.println("   button y            : " + buttonLocation.getY());

        // ── 9. getSize() — width, height ─────────────────────────
        System.out.println("\n9. getSize()");
        Dimension usernameSize = userInput.getSize();
        System.out.println("   username width      : " + usernameSize.getWidth());
        System.out.println("   username height     : " + usernameSize.getHeight());

        Dimension buttonSize = btn.getSize();
        System.out.println("   button width        : " + buttonSize.getWidth());
        System.out.println("   button height       : " + buttonSize.getHeight());

        // ── 10. clear() ───────────────────────────────────────────
        System.out.println("\n10. clear()");
        userInput.sendKeys("some text");
        System.out.println("   Before clear: " + userInput.getAttribute("value"));
        userInput.clear();
        System.out.println("   After clear : " + userInput.getAttribute("value")); // empty

        driver.quit();
    }
}
