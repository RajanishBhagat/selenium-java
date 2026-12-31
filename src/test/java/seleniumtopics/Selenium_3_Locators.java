package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

/*
   - Selenium Locators : 8 By.* Strategies + Dynamic XPath + findElement vs findElements
   - A locator tells WebDriver HOW to find an element in the DOM.
   - Selenium's By class provides 8 built-in strategies.

   ─── 8 By.* Strategies ───────────────────────────────────────────────────────
        Strategy              Syntax                             Best when
        By.id()               By.id("username")                  Element has a unique id
        By.name()             By.name("username")                Element has a name attribute
        By.className()        By.className("radius")             Single class, no spaces
        By.tagName()          By.tagName("input")                You want ALL elements of a type
        By.linkText()         By.linkText("Forgot Password?")    Exact anchor text match
        By.partialLinkText()  By.partialLinkText("Forgot")       Partial anchor text match
        By.cssSelector()      By.cssSelector("#username")        Fast, flexible, widely used
        By.xpath()            By.xpath("//input[@id='username']") Complex DOM traversal, text match

   ─── findElement() vs findElements() ─────────────────────────────────────────
        findElement()     Returns ONE WebElement. Throws NoSuchElementException if not found.
        findElements()    Returns List<WebElement>. Returns EMPTY list (no exception) if not found.

   ─── Dynamic XPath patterns ──────────────────────────────────────────────────
        contains()        //input[contains(@class,'radius')]      Partial attribute match
        starts-with()     //input[starts-with(@id,'user')]        Starts-with match
        text()            //a[text()='Sign In']                   Exact text match
        contains(text())  //a[contains(text(),'Sign')]            Partial text match
        normalize-space() //a[normalize-space()='Sign In']        Trims whitespace before matching
        following-sibling //label/following-sibling::input        Sibling element
        parent ::         //input[@id='username']/..              Parent of an element
        ancestor::        //button/ancestor::form                 Ancestor traversal

   - Interview Questions:
        Q: Which locator is the fastest?
        A: By.id() is the fastest because browsers index elements by ID.
           Order: id > name > cssSelector > xpath.

        Q: What is the difference between cssSelector and XPath?
        A: cssSelector is faster and simpler for attribute/class matching.
           XPath also supports text matching, parent traversal and more complex logic.

        Q: What is the difference between absolute and relative XPath?
        A: Absolute XPath starts from root: /html/body/div[1]/input  — brittle.
           Relative XPath starts from anywhere: //input[@id='username'] — robust.

        Q: findElement vs findElements?
        A: findElement() throws NoSuchElementException if no match.
           findElements() returns an empty list — never throws.
 */
public class Selenium_3_Locators {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // ══════════════════════════════════════════════════════════
        //  Login page — demonstrates By.id, name, className, CSS, XPath
        // ══════════════════════════════════════════════════════════
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("=== 8 Locator Strategies ===\n");

        // 1. By.id — fastest, most reliable
        WebElement byId = driver.findElement(By.id("username"));
        byId.sendKeys("tomsmith");
        System.out.println("1. By.id()           → found: " + byId.getTagName());

        // 2. By.name
        WebElement byName = driver.findElement(By.name("password"));
        byName.sendKeys("SuperSecretPassword!");
        System.out.println("2. By.name()         → found: " + byName.getAttribute("id"));

        // 3. By.className
        WebElement byClass = driver.findElement(By.className("radius"));
        System.out.println("3. By.className()    → found: " + byClass.getTagName()
            + " text=" + byClass.getText());

        // 4. By.tagName — usually returns multiple elements; here we use it on a unique tag
        WebElement byTag = driver.findElement(By.tagName("h2"));
        System.out.println("4. By.tagName()      → found: " + byTag.getText());

        // 5. By.cssSelector — versatile, fast
        WebElement byCss = driver.findElement(By.cssSelector("input[id='username']"));
        System.out.println("5. By.cssSelector()  → found: id=" + byCss.getAttribute("id"));

        // 6. By.xpath — full flexibility
        WebElement byXpath = driver.findElement(By.xpath("//input[@name='password']"));
        System.out.println("6. By.xpath()        → found: name=" + byXpath.getAttribute("name"));

        // ── Home page — demonstrates linkText and partialLinkText ──
        driver.get("https://the-internet.herokuapp.com/");

        // 7. By.linkText — exact anchor text
        WebElement byLinkText = driver.findElement(By.linkText("Form Authentication"));
        System.out.println("7. By.linkText()     → found: " + byLinkText.getText());

        // 8. By.partialLinkText — partial anchor text
        WebElement byPartial = driver.findElement(By.partialLinkText("Form Auth"));
        System.out.println("8. By.partialLinkText() → found: " + byPartial.getText());

        // ══════════════════════════════════════════════════════════
        //  findElements() — returns a List (never throws)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== findElement() vs findElements() ===\n");

        // All anchor tags on the home page
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("All links on home page: " + allLinks.size());

        // Print first 5 link texts
        allLinks.stream().limit(5)
                .forEach(l -> System.out.println("  Link: " + l.getText()));

        // findElements returns empty list when no match — does NOT throw
        List<WebElement> noMatch = driver.findElements(By.id("doesNotExist"));
        System.out.println("\nfindElements (no match): " + noMatch.size() + " elements (empty, no exception)");

        // ══════════════════════════════════════════════════════════
        //  CSS Selector patterns
        // ══════════════════════════════════════════════════════════
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("\n=== CSS Selector Patterns ===\n");

        // #id
        driver.findElement(By.cssSelector("#username")).sendKeys("tomsmith");
        System.out.println("CSS #id              → " + driver.findElement(By.cssSelector("#username")).getAttribute("value"));

        // tag[attribute='value']
        WebElement passAttr = driver.findElement(By.cssSelector("input[type='password']"));
        System.out.println("CSS tag[attr]        → type=" + passAttr.getAttribute("type"));

        // tag.className
        WebElement btnClass = driver.findElement(By.cssSelector("button.radius"));
        System.out.println("CSS tag.class        → " + btnClass.getText());

        // parent > child
        WebElement formButton = driver.findElement(By.cssSelector("form#login button"));
        System.out.println("CSS parent>child     → " + formButton.getText());

        // ══════════════════════════════════════════════════════════
        //  Dynamic XPath patterns
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== Dynamic XPath Patterns ===\n");

        // contains() — partial attribute match
        WebElement xpContains = driver.findElement(By.xpath("//button[contains(@class,'radius')]"));
        System.out.println("contains(@class)     → " + xpContains.getText());

        // starts-with() — attribute starts with value
        WebElement xpStartsWith = driver.findElement(By.xpath("//input[starts-with(@id,'user')]"));
        System.out.println("starts-with(@id)     → id=" + xpStartsWith.getAttribute("id"));

        // text() — exact text match on a tag
        WebElement xpText = driver.findElement(By.xpath("//label[text()='Username']"));
        System.out.println("text()               → " + xpText.getText());

        // contains(text()) — partial text match
        WebElement xpContainsText = driver.findElement(By.xpath("//label[contains(text(),'Pass')]"));
        System.out.println("contains(text())     → " + xpContainsText.getText());

        // normalize-space() — trims whitespace
        WebElement xpNorm = driver.findElement(By.xpath("//label[normalize-space()='Username']"));
        System.out.println("normalize-space()    → " + xpNorm.getText());

        // following-sibling — sibling element
        WebElement xpSibling = driver.findElement(
            By.xpath("//label[normalize-space()='Username']/following-sibling::input")
        );
        System.out.println("following-sibling    → id=" + xpSibling.getAttribute("id"));

        // parent (..) — go up one level
        WebElement xpParent = driver.findElement(
            By.xpath("//input[@id='username']/..")
        );
        System.out.println("parent (..)          → tag=" + xpParent.getTagName());

        driver.quit();
    }
}
