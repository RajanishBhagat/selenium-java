package seleniumtopics;

//import org.openqa.selenium.UnexpectedTagNameException;


/*
   - Remaining Topics: submit(), visibilityOf(element), moveToElement with offset,
     all 5 missing Exceptions, Browser.grantPermissions / setPermission (CDP)

   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   COVERED IN THIS FILE:
   1.  WebElement.submit()
   2.  ExpectedConditions.visibilityOf(element)  — takes WebElement (not By)
   3.  Actions.moveToElement(element, xOffset, yOffset)  — 3-arg variant
   4.  ElementClickInterceptedException  — element covered by overlay
   5.  ElementNotInteractableException  — element hidden or disabled
   6.  NoSuchWindowException  — switched to closed window
   7.  UnexpectedTagNameException  — Select used on non-<select>
   8.  InvalidSelectorException  — malformed XPath or CSS
   9.  Browser.grantPermissions (CDP)  — pre-grant browser permissions
   10. Browser.setPermission (CDP)  — deny a specific permission
   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

   - Interview Questions:
        Q: Difference between visibilityOf(element) and visibilityOfElementLocated(By)?
        A: visibilityOfElementLocated(By) locates the element first and waits for it to
           become visible. visibilityOf(WebElement) takes an already-found element and
           only checks its visibility — useful when you already have the reference.

        Q: What is ElementClickInterceptedException?
        A: Thrown when another element (e.g. a cookie banner, sticky header, loading
           overlay) is covering the target element. Fix: scroll it into view, wait for
           the overlay to disappear, or use a JS click as a last resort.

        Q: Difference between ElementClickInterceptedException and ElementNotInteractableException?
        A: ElementClickInterceptedException — element is blocked by another element.
           ElementNotInteractableException — element itself is hidden, disabled, or
           zero-size (not in the visible layout).

        Q: What causes UnexpectedTagNameException?
        A: Creating new Select(element) where element is NOT a <select> tag.
           Always verify the element's tag with getTagName() first.

        Q: How do you use Browser.grantPermissions()?
        A: It pre-grants browser permissions (geolocation, notifications, clipboard)
           before the page requests them, preventing the browser permission dialog.
 */
/*
public class Selenium_44_RemainingTopics {

    public static void main(String[] args) throws Exception {

        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox");
        ChromeDriver driver = new ChromeDriver(opts);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions    = new Actions(driver);

        // ══════════════════════════════════════════════════════════
        //  1. WebElement.submit()
        //     Submits the form containing this element.
        //     Equivalent to clicking the submit button on the form.
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. WebElement.submit() ===\n");

        driver.get("https://the-internet.herokuapp.com/login");
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));

        usernameField.sendKeys("tomsmith");
        passwordField.sendKeys("SuperSecretPassword!");

        // submit() submits the entire form — no need to click the button
        usernameField.submit();

        wait.until(ExpectedConditions.urlContains("/secure"));
        System.out.println("submit() result URL: " + driver.getCurrentUrl());
        System.out.println("submit() — works on any element inside <form>");

        // ══════════════════════════════════════════════════════════
        //  2. ExpectedConditions.visibilityOf(WebElement)
        //     Takes an already-found WebElement, waits until it's visible.
        //     Different from visibilityOfElementLocated(By) which finds first.
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. ExpectedConditions.visibilityOf(element) ===\n");

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        driver.findElement(By.cssSelector("#start button")).click();

        // Find element BEFORE it is visible (it exists but is hidden)
        WebElement finishElement = driver.findElement(By.id("finish"));

        // visibilityOf(element) waits until the already-found element becomes visible
        WebElement visibleFinish = wait.until(
            ExpectedConditions.visibilityOf(finishElement)
        );
        System.out.println("visibilityOf(element) text: " + visibleFinish.getText());

        // Compare with visibilityOfElementLocated(By):
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        driver.findElement(By.cssSelector("#start button")).click();

        // visibilityOfElementLocated(By) locates AND waits in one call
        WebElement finishByLocator = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );
        System.out.println("visibilityOfElementLocated(By) text: " + finishByLocator.getText());
        System.out.println("Both approaches produce the same result.");

        // ══════════════════════════════════════════════════════════
        //  3. Actions.moveToElement(element, xOffset, yOffset)
        //     Moves the mouse to the ELEMENT CENTRE + (xOffset, yOffset) pixels.
        //     Used for precise positioning within a large element.
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 3. Actions.moveToElement(element, xOffset, yOffset) ===\n");

        driver.get("https://the-internet.herokuapp.com/hovers");

        List<WebElement> figures = driver.findElements(By.cssSelector(".figure"));
        WebElement figure1 = figures.get(0);

        int w = figure1.getSize().getWidth();
        int h = figure1.getSize().getHeight();
        System.out.println("Figure size: " + w + " x " + h);

        // Move to centre of element (0, 0 offset = default moveToElement behaviour)
        actions.moveToElement(figure1, 0, 0).perform();
        System.out.println("moveToElement(element, 0, 0) — moved to centre");

        // Move to top-left corner of element
        actions.moveToElement(figure1, -w / 2, -h / 2).perform();
        System.out.println("moveToElement(element, -w/2, -h/2) — moved to top-left");

        // Move to right edge of element
        actions.moveToElement(figure1, w / 2 - 5, 0).perform();
        System.out.println("moveToElement(element, w/2-5, 0) — moved to right edge");

        // ══════════════════════════════════════════════════════════
        //  4–8. Common Selenium Exceptions — causes and fixes
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 4–8. Common Selenium Exceptions ===\n");

        // 4. ElementClickInterceptedException
        // Occurs when another element covers the target element
        System.out.println("--- 4. ElementClickInterceptedException ---");
        try {
            driver.get("https://the-internet.herokuapp.com/entry_ad");
            // Modal may overlay the page — clicking through it throws this exception
            WebElement overlayBtn = driver.findElement(By.cssSelector(".modal-footer p"));
            if (overlayBtn.isDisplayed()) overlayBtn.click();

            WebElement link = driver.findElement(By.linkText("Click Here"));
            try {
                link.click();
            } catch (ElementClickInterceptedException e) {
                System.out.println("  Caught ElementClickInterceptedException");
                // Fix 1: scroll the element into centre view
                ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'})", link);
                // Fix 2: wait for any overlay to disappear, then click again
                wait.until(ExpectedConditions.elementToBeClickable(link)).click();
                System.out.println("  Fixed: scrolled into view and retried");
            }
        } catch (Exception e) {
            System.out.println("  Demo: ElementClickInterceptedException happens when " +
                "an overlay/banner covers the target element.");
        }

        // 5. ElementNotInteractableException
        // Occurs when element is hidden, disabled or zero-size
        System.out.println("\n--- 5. ElementNotInteractableException ---");
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        WebElement disabledInput = driver.findElement(By.cssSelector("#input-example input"));
        try {
            disabledInput.sendKeys("test"); // disabled input — throws ElementNotInteractableException
        } catch (ElementNotInteractableException e) {
            System.out.println("  Caught ElementNotInteractableException: input is disabled");
            // Fix: wait until it becomes clickable (enabled)
            driver.findElement(By.cssSelector("#input-example button")).click();
            WebElement enabledInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("#input-example input"))
            );
            enabledInput.sendKeys("now it works!");
            System.out.println("  Fixed: waited for element to become enabled. Value: "
                + enabledInput.getDomProperty("value"));
        }

        // 6. NoSuchWindowException
        // Occurs when switching to a window handle that no longer exists
        System.out.println("\n--- 6. NoSuchWindowException ---");
        String mainWindow = driver.getWindowHandle();
        driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
        String newTab = driver.getWindowHandle();
        driver.close(); // close the new tab

        try {
            driver.switchTo().window(newTab); // switch to closed tab — throws NoSuchWindowException
        } catch (NoSuchWindowException e) {
            System.out.println("  Caught NoSuchWindowException: window already closed");
            // Fix: switch back to main window
            driver.switchTo().window(mainWindow);
            System.out.println("  Fixed: switched back to main window — " + driver.getTitle());
        }

        // 7. UnexpectedTagNameException
        // Occurs when Select is used on a non-<select> element
        System.out.println("\n--- 7. UnexpectedTagNameException ---");
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement notASelect = driver.findElement(By.id("username")); // <input>, not <select>
        try {
            new Select(notASelect); // throws UnexpectedTagNameException
        } catch (UnexpectedTagNameException e) {
            System.out.println("  Caught UnexpectedTagNameException: "
                + e.getMessage().split("\n")[0]);
            System.out.println("  Tag was: " + notASelect.getTagName() + " (expected 'select')");
            // Fix: verify tag before creating Select
            System.out.println("  Fix: check getTagName().equals(\"select\") before new Select()");
        }

        // 8. InvalidSelectorException
        // Occurs when XPath or CSS selector syntax is malformed
        System.out.println("\n--- 8. InvalidSelectorException ---");
        try {
            driver.findElement(By.xpath("//[invalid xpath!")); // malformed XPath
        } catch (InvalidSelectorException e) {
            System.out.println("  Caught InvalidSelectorException (XPath): malformed XPath");
        }
        try {
            driver.findElement(By.cssSelector("##invalid-css")); // malformed CSS
        } catch (InvalidSelectorException e) {
            System.out.println("  Caught InvalidSelectorException (CSS): malformed CSS selector");
        }
        System.out.println("  Fix: test selectors in browser DevTools before using in code");

        // ══════════════════════════════════════════════════════════
        //  9–10. Browser.grantPermissions + Browser.setPermission (CDP)
        //  Grant or deny browser permissions before the page requests them
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 9. Browser.grantPermissions (CDP) ===\n");

        ChromeOptions permOpts = new ChromeOptions();
        permOpts.addArguments("--headless=new", "--no-sandbox");
        ChromeDriver permDriver = new ChromeDriver(permOpts);
        DevTools devTools = permDriver.getDevTools();
        devTools.createSession();

        // Grant GEOLOCATION permission for a specific origin
        devTools.send(Browser.grantPermissions(
            List.of(PermissionType.GEOLOCATION),
            Optional.empty(),
            Optional.of("https://the-internet.herokuapp.com")
        ));
        System.out.println("GEOLOCATION permission granted for the-internet.herokuapp.com");

        permDriver.get("https://the-internet.herokuapp.com/geolocation");
        permDriver.findElement(By.cssSelector("#content button")).click();
        Thread.sleep(1500);
        try {
            String location = permDriver.findElement(By.id("demo")).getText();
            System.out.println("Geolocation result: " + location);
        } catch (Exception e) {
            System.out.println("Geolocation result: (see page — permission was pre-granted)");
        }

        // Reset all permissions
        devTools.send(Browser.resetPermissions(Optional.empty()));
        System.out.println("All permissions reset.");

        System.out.println("\n=== 10. Browser.setPermission (CDP) — DENY ===\n");

        // Deny NOTIFICATIONS permission
        devTools.send(Browser.setPermission(
            new PermissionDescriptor(
                "notifications",
                Optional.empty(),
                Optional.empty(),
                Optional.empty(),
                Optional.empty()
            ),
            PermissionSetting.DENIED,
            Optional.empty(),
            Optional.empty()
        ));
        System.out.println("NOTIFICATIONS permission DENIED via Browser.setPermission");

        // Grant CLIPBOARD_READ_WRITE
        devTools.send(Browser.grantPermissions(
            List.of(PermissionType.CLIPBOARD_READ_WRITE),
            Optional.empty(),
            Optional.of("https://the-internet.herokuapp.com")
        ));
        System.out.println("CLIPBOARD_READ_WRITE permission GRANTED");

        // Reset before quitting
        devTools.send(Browser.resetPermissions(Optional.empty()));
        permDriver.quit();
        driver.quit();

        System.out.println("\nAll remaining topics demonstrated.");
    }
}
*/