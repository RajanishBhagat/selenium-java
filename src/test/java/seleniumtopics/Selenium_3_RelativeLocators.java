package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.List;

/*
   - Selenium 4 Locators: RelativeLocator, ByChained, ByAll
   - Selenium 4 introduced new locator strategies to make finding elements
     more intuitive and flexible.

   ─── RelativeLocator (Friendly Locators) ───────────────────────────────────
   - Finds elements based on their VISUAL POSITION relative to another element.
   - Import: import org.openqa.selenium.support.locators.RelativeLocator;
   - Syntax: RelativeLocator.with(By.<strategy>).<direction>(referenceElement)

        Method                         Finds element that is ...
        .above(element/By)         ... above the reference element
        .below(element/By)         ... below the reference element
        .toLeftOf(element/By)      ... to the left of the reference element
        .toRightOf(element/By)     ... to the right of the reference element
        .near(element/By)          ... within 50px of the reference element
        .near(element/By, pixels)  ... within N pixels of the reference element

   - Use case: when a target element has no stable locator but sits close to
     a labelled element.
   - Limitation: depends on visual layout; may break with responsive design changes.

   ─── ByChained ─────────────────────────────────────────────────────────────
   - Finds an element by searching INSIDE the result of a previous locator.
   - Equivalent to: first find parent → then find child inside it.
   - Import: import org.openqa.selenium.support.pagefactory.ByChained;

   ─── ByAll ─────────────────────────────────────────────────────────────────
   - Returns ALL elements that match ANY of the given locators (logical OR).
   - Import: import org.openqa.selenium.support.pagefactory.ByAll;

   - Interview Questions:
        Q: What are relative locators in Selenium 4?
        A: Relative locators (friendly locators) find elements by their visual
           position relative to a reference element: above, below, toLeftOf,
           toRightOf, near.

        Q: When should you use relative locators?
        A: When a target element has no unique identifier but is consistently
           positioned near a well-identified element.

        Q: What is ByChained?
        A: ByChained narrows the search by first finding a parent element, then
           locating the target inside that parent — similar to parent > child.

        Q: What is ByAll?
        A: ByAll returns elements matching ANY of the provided locators (OR logic),
           useful when an element may be identified by one of several attributes.
 */
public class Selenium_3_RelativeLocators {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // ══════════════════════════════════════════════════════════
        //  RelativeLocator demo — Login page
        // ══════════════════════════════════════════════════════════
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("=== RelativeLocator ===\n");

        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton   = driver.findElement(By.cssSelector("button.radius"));

        // 1. BELOW — find the element below the username field
        WebElement belowUsername = driver.findElement(
            RelativeLocator.with(By.tagName("input")).below(usernameField)
        );
        System.out.println("below(usernameField) → id: " + belowUsername.getAttribute("id"));

        // 2. ABOVE — find the element above the login button
        WebElement aboveButton = driver.findElement(
            RelativeLocator.with(By.tagName("input")).above(loginButton)
        );
        System.out.println("above(loginButton)   → id: " + aboveButton.getAttribute("id"));

        // 3. NEAR — find labels within 100px of the password field
        List<WebElement> nearPassword = driver.findElements(
            RelativeLocator.with(By.tagName("label")).near(passwordField, 100)
        );
        System.out.println("near(passwordField, 100px) labels found: " + nearPassword.size());
        nearPassword.forEach(e -> System.out.println("  Label text: " + e.getText()));

        // 4. BELOW using By instead of WebElement
        WebElement belowByLocator = driver.findElement(
            RelativeLocator.with(By.tagName("input")).below(By.id("username"))
        );
        System.out.println("below(By.id('username')) → id: " + belowByLocator.getAttribute("id"));

        // ══════════════════════════════════════════════════════════
        //  ByChained demo — find button INSIDE the login form
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== ByChained ===\n");

        // Find the form first (#login), then find the button inside it
        WebElement buttonInForm = driver.findElement(
            new ByChained(By.id("login"), By.tagName("button"))
        );
        System.out.println("ByChained(#login → button) text : " + buttonInForm.getText());
        System.out.println("ByChained button class          : " + buttonInForm.getAttribute("class"));

        // Find an input inside the form
        WebElement inputInForm = driver.findElement(
            new ByChained(By.id("login"), By.name("username"))
        );
        System.out.println("ByChained(#login → input[name=username]) id : " + inputInForm.getAttribute("id"));

        // ══════════════════════════════════════════════════════════
        //  ByAll demo — match elements by EITHER locator (OR logic)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== ByAll ===\n");

        // Return elements matching id="username" OR id="password"
        List<WebElement> allInputs = driver.findElements(
            new ByAll(By.id("username"), By.id("password"))
        );
        System.out.println("ByAll(id=username OR id=password) matched: " + allInputs.size());
        allInputs.forEach(e -> System.out.println(
            "  id=" + e.getAttribute("id") + "  type=" + e.getAttribute("type"))
        );

        // Match by cssSelector OR by name
        List<WebElement> combined = driver.findElements(
            new ByAll(By.cssSelector("button.radius"), By.id("username"))
        );
        System.out.println("ByAll(button.radius OR id=username) matched: " + combined.size());

        driver.quit();
    }
}
