package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v137.network.Network;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

/*
   - Advanced Actions API + Advanced JavaScriptExecutor + CDP Network Events

   ── Actions.pause() ───────────────────────────────────────────────────────────
   - pause(Duration) adds a wait into an Actions chain.
   - Useful when a CSS transition or animation must complete before the next step.

   ── Actions.moveByOffset() ────────────────────────────────────────────────────
   - moveByOffset(xOffset, yOffset) moves the mouse by a pixel offset
     from its CURRENT position.
   - Useful for sliders, drawing on canvas, or when no target element exists.
   - Different from moveToElement() which moves relative to an element.

   ── Keys.chord() ──────────────────────────────────────────────────────────────
   - Keys.chord(key1, key2, ...) creates a CharSequence that presses all keys
     simultaneously (like a keyboard shortcut).
   - Commonly used for Ctrl+A (select all), Ctrl+C (copy), Ctrl+V (paste).

   ── JavaScriptExecutor Advanced ───────────────────────────────────────────────
   - Highlight element: add a coloured border for visual debugging
   - getBoundingClientRect(): get precise element position and size
   - document.readyState: check if page has fully loaded

   ── CDP Network Events ────────────────────────────────────────────────────────
   - Network.responseReceived: fires when a response is received
   - Network.loadingFailed: fires when a resource fails to load

   - Interview Questions:
        Q: What is Actions.pause() used for?
        A: It inserts a timed delay into an Actions chain, allowing CSS
           transitions or animations to complete before the next step executes.

        Q: What is the difference between moveToElement() and moveByOffset()?
        A: moveToElement() moves to the centre of a WebElement.
           moveByOffset() moves by pixels relative to the CURRENT mouse position.

        Q: What does Keys.chord() do?
        A: It creates a combined keystroke CharSequence — all specified keys are
           pressed and released together (like a keyboard shortcut).

        Q: How do you highlight an element using JavaScript?
        A: js.executeScript("arguments[0].style.border='3px solid red'", element);
 */
public class Selenium_29_ActionsAndJSAdvanced {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox");
        ChromeDriver driver = new ChromeDriver(opts);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        // ══════════════════════════════════════════════════════════
        //  1. Actions.pause(Duration) — wait within an action chain
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. Actions.pause(Duration) ===\n");

        driver.get("https://the-internet.herokuapp.com/hovers");

        WebElement figure = driver.findElement(By.cssSelector(".figure"));

        // pause() lets CSS hover transitions finish before reading the result
        actions.moveToElement(figure)
               .pause(Duration.ofMillis(500))   // wait 500ms for CSS transition
               .perform();

        WebElement caption = driver.findElement(By.cssSelector(".figcaption h5"));
        System.out.println("Caption after pause: " + caption.getText());

        // Chain with multiple pauses
        driver.get("https://the-internet.herokuapp.com/context_menu");
        WebElement hotspot = driver.findElement(By.id("hot-spot"));

        actions.moveToElement(hotspot)
               .pause(Duration.ofMillis(200))   // pause before right-click
               .contextClick()
               .pause(Duration.ofMillis(200))   // pause after right-click
               .perform();

        driver.switchTo().alert().accept();
        System.out.println("Right-click with pauses worked.");

        // ══════════════════════════════════════════════════════════
        //  2. Actions.moveByOffset() — move by pixel offset
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. Actions.moveByOffset() ===\n");

        driver.get("https://the-internet.herokuapp.com/horizontal_slider");
        WebElement slider = driver.findElement(By.cssSelector("input[type='range']"));
        WebElement value  = driver.findElement(By.id("range"));

        // Click slider to focus, then move mouse by offset
        actions.click(slider).perform();
        System.out.println("Slider value before moveByOffset: " + value.getText());

        // Move right by 50px offset from current mouse position
        actions.moveByOffset(50, 0).perform();
        System.out.println("After moveByOffset(50,0): " + value.getText());

        // Move left by 100px offset
        actions.moveByOffset(-100, 0).perform();
        System.out.println("After moveByOffset(-100,0): " + value.getText());

        // ══════════════════════════════════════════════════════════
        //  3. Keys.chord() — simultaneous key combinations
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 3. Keys.chord() ===\n");

        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement input = driver.findElement(By.tagName("input"));

        input.sendKeys("Hello World 12345");
        System.out.println("After typing     : " + input.getDomProperty("value"));

        // Ctrl+A (or Cmd+A on Mac) — select all text
        String modifier = System.getProperty("os.name").toLowerCase().contains("mac")
            ? Keys.COMMAND.toString() : Keys.CONTROL.toString();

        input.sendKeys(Keys.chord(modifier, "a"));   // select all
        System.out.println("After Ctrl+A     : text selected");

        // Ctrl+C — copy
        input.sendKeys(Keys.chord(modifier, "c"));
        System.out.println("After Ctrl+C     : text copied");

        // Clear and paste
        input.clear();
        input.sendKeys(Keys.chord(modifier, "v"));
        System.out.println("After Ctrl+V     : " + input.getDomProperty("value"));

        // Ctrl+Z — undo
        input.sendKeys(Keys.chord(modifier, "z"));
        System.out.println("After Ctrl+Z     : " + input.getDomProperty("value"));

        // ══════════════════════════════════════════════════════════
        //  4. JS Highlight element — visual debugging aid
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 4. JS Highlight element ===\n");

        driver.get("https://the-internet.herokuapp.com/login");
        WebElement userField = driver.findElement(By.id("username"));
        WebElement passField = driver.findElement(By.id("password"));
        WebElement loginBtn  = driver.findElement(By.cssSelector("button.radius"));

        // Add a red border — useful for visual debugging
        js.executeScript("arguments[0].style.border='3px solid red'",   userField);
        js.executeScript("arguments[0].style.border='3px solid blue'",  passField);
        js.executeScript("arguments[0].style.border='3px solid green'", loginBtn);
        js.executeScript("arguments[0].style.backgroundColor='yellow'", userField);
        System.out.println("Elements highlighted: username=red, password=blue, button=green");

        // Remove highlight
        js.executeScript("arguments[0].style.border=''", userField);
        js.executeScript("arguments[0].style.backgroundColor=''", userField);
        System.out.println("Highlight removed from username field.");

        // ══════════════════════════════════════════════════════════
        //  5. JS getBoundingClientRect() — precise position and size
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 5. JS getBoundingClientRect() ===\n");

        WebElement btn = driver.findElement(By.cssSelector("button.radius"));

        // getBoundingClientRect returns x, y, width, height, top, left, right, bottom
        @SuppressWarnings("unchecked")
        java.util.Map<String, Object> rect = (java.util.Map<String, Object>)
            js.executeScript("""
                const r = arguments[0].getBoundingClientRect();
                return {
                    x:      r.x,
                    y:      r.y,
                    width:  r.width,
                    height: r.height,
                    top:    r.top,
                    left:   r.left,
                    right:  r.right,
                    bottom: r.bottom
                };
            """, btn);

        System.out.println("Login button getBoundingClientRect:");
        rect.forEach((k, v) -> System.out.printf("  %-8s: %s%n", k, v));

        // Check if element is fully within the viewport
        Boolean inViewport = (Boolean) js.executeScript("""
            const r = arguments[0].getBoundingClientRect();
            return r.top >= 0
                && r.left >= 0
                && r.bottom <= window.innerHeight
                && r.right  <= window.innerWidth;
        """, btn);
        System.out.println("Login button in viewport: " + inViewport);

        // ══════════════════════════════════════════════════════════
        //  6. table pagination loop
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 6. Table pagination loop ===\n");

        // The-internet tables don't have pagination, using the pattern
        driver.get("https://the-internet.herokuapp.com/tables");

        // Pattern: collect all rows, handling pagination if present
        List<String> allFirstNames = new ArrayList<>();
        int page = 1;

        while (true) {
            // Read current page rows
            List<WebElement> rows = driver.findElements(
                By.cssSelector("#table1 tbody tr")
            );
            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));
                if (!cells.isEmpty()) {
                    allFirstNames.add(cells.get(1).getText()); // First Name column
                }
            }
            System.out.println("Page " + page + ": " + rows.size() + " rows collected");

            // Check for Next button — break if disabled or absent
            List<WebElement> nextBtn = driver.findElements(By.cssSelector("a.next, button.next"));
            if (nextBtn.isEmpty() || !nextBtn.get(0).isEnabled()) {
                System.out.println("No more pages. Total rows: " + allFirstNames.size());
                break;
            }
            nextBtn.get(0).click();
            page++;
            if (page > 10) break; // safety limit
        }
        System.out.println("All first names: " + allFirstNames);

        // ══════════════════════════════════════════════════════════
        //  7. CDP Network.responseReceived + Network.loadingFailed
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 7. CDP Network.responseReceived + loadingFailed ===\n");

        DevTools devTools = driver.getDevTools();
        devTools.createSession();
        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));

        List<String> responses = new CopyOnWriteArrayList<>();
        List<String> failures  = new CopyOnWriteArrayList<>();

        // Listen for every network response
        devTools.addListener(Network.responseReceived(), event -> {
            String url    = event.getResponse().getUrl();
            int    status = event.getResponse().getStatus();
            responses.add(status + " " + url);
        });

        // Listen for every failed network request
        devTools.addListener(Network.loadingFailed(), event ->
            failures.add(event.getRequestId() + " — " + event.getErrorText())
        );

        driver.get("https://the-internet.herokuapp.com/");
        Thread.sleep(1500);  // let all requests complete

        System.out.println("Network responses captured: " + responses.size());
        responses.stream().limit(5)
                 .forEach(r -> System.out.println("  " + r));

        System.out.println("Network failures captured : " + failures.size());
        failures.forEach(f -> System.out.println("  FAILED: " + f));

        devTools.send(Network.disable());
        driver.quit();
    }
}
