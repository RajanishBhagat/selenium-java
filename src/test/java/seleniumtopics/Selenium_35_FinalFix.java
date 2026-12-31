package seleniumtopics;

/*
   - Two remaining topics:
        1. ExpectedConditions.invisibilityOf(WebElement)
        2. Network.getResponseBody(requestId) — CDP

   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   1. invisibilityOf(WebElement) vs invisibilityOfElementLocated(By)
   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   - invisibilityOfElementLocated(By locator)
        Finds the element first, then waits until it is not visible.
        Use when you don't have a WebElement reference yet.

   - invisibilityOf(WebElement element)
        Takes an ALREADY-FOUND WebElement and waits until it becomes invisible.
        Use when you already have the element reference (e.g. a modal you just located).

   Both return boolean (true when invisible).

   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   2. Network.getResponseBody(requestId)
   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   - After Network.responseReceived fires, call Network.getResponseBody(requestId)
     to read the response body as a String.
   - Used to intercept AJAX/API responses, verify JSON payloads, or capture
     downloaded file content without saving to disk.
   - Only works for text responses; binary/Blob responses may not be available.

   - Interview Questions:
        Q: Difference between invisibilityOf(element) and invisibilityOfElementLocated(By)?
        A: invisibilityOfElementLocated(By) locates the element then checks visibility.
           invisibilityOf(WebElement) skips location — works on a reference you already have.
           Use invisibilityOf() when you loaded the element before the action that hides it.

        Q: What does Network.getResponseBody() return?
        A: A GetResponseBodyResponse with getBody() (String) and getBase64Encoded() (Boolean).
           If base64Encoded is true, the body is Base64-encoded binary data.
 */
/*
public class Selenium_45_FinalFix {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox");
        ChromeDriver driver = new ChromeDriver(opts);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ══════════════════════════════════════════════════════════
        //  1. ExpectedConditions.invisibilityOf(WebElement)
        //     Waits until an already-found element becomes invisible
        // ══════════════════════════════════════════════════════════
        System.out.println("=== 1. invisibilityOf(WebElement) ===\n");

        driver.get("https://the-internet.herokuapp.com/entry_ad");

        // Locate the modal BEFORE it is dismissed — we have the reference
        WebElement modal = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("modal"))
        );
        System.out.println("Modal located and visible: " + modal.isDisplayed());

        // Click the close button
        modal.findElement(By.cssSelector(".modal-footer p")).click();

        // invisibilityOf(element) — waits until the KNOWN reference becomes invisible
        // Does NOT re-locate the element; uses the existing WebElement reference
        boolean isInvisible = wait.until(ExpectedConditions.invisibilityOf(modal));
        System.out.println("After close — invisibilityOf(modal): " + isInvisible); // true

        // Compare: invisibilityOfElementLocated(By) locates first then checks
        driver.navigate().refresh();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("modal")));
        driver.findElement(By.cssSelector(".modal-footer p")).click();

        boolean isInvisibleByLocator = wait.until(
            ExpectedConditions.invisibilityOfElementLocated(By.id("modal"))
        );
        System.out.println("invisibilityOfElementLocated(By): " + isInvisibleByLocator);

        System.out.println("\nSummary:");
        System.out.println("  invisibilityOf(element)             — use existing reference");
        System.out.println("  invisibilityOfElementLocated(By)    — find element, then check");

        // Also works for toasts, loading spinners, overlays
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        driver.findElement(By.cssSelector("#checkbox-example button")).click();

        // Find the checkbox before it disappears
        WebElement checkbox = driver.findElement(By.cssSelector("#checkbox-example input"));
        System.out.println("\nCheckbox before remove: " + checkbox.isDisplayed());

        // Wait until the reference we hold becomes stale/invisible
        wait.until(ExpectedConditions.invisibilityOf(checkbox));
        System.out.println("invisibilityOf(checkbox): true — checkbox removed");

        // ══════════════════════════════════════════════════════════
        //  2. Network.getResponseBody(requestId) — CDP
        //     Read the response body of a completed network request
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== 2. Network.getResponseBody(requestId) ===\n");

        DevTools devTools = driver.getDevTools();
        devTools.createSession();
        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));

        // Track request IDs for completed responses
        java.util.concurrent.ConcurrentHashMap<Network.RequestId, String> responseMap
            = new java.util.concurrent.ConcurrentHashMap<>();

        devTools.addListener(Network.responseReceived(), event -> {
            String url = event.getResponse().getUrl();
            // Track HTML and JSON responses
            if (url.contains("the-internet.herokuapp.com") && !url.endsWith(".png")) {
                responseMap.put(event.getRequestId(), url);
            }
        });

        driver.get("https://the-internet.herokuapp.com/");
        Thread.sleep(1500);

        System.out.println("Responses captured: " + responseMap.size());

        // Read the response body for each tracked request
        int shown = 0;
        for (java.util.Map.Entry<Network.RequestId, String> entry : responseMap.entrySet()) {
            if (shown >= 2) break;
            try {
                // getResponseBody returns body + whether it is base64-encoded
                Network.GetResponseBodyResponse bodyResponse =
                    devTools.send(Network.getResponseBody(entry.getKey()));

                String body    = bodyResponse.getBody();
                boolean isB64  = bodyResponse.getBase64Encoded().orElse(false);
                System.out.printf("URL    : %s%n", entry.getValue());
                System.out.printf("Base64 : %b%n", isB64);
                System.out.printf("Body   : %s...%n%n",
                    body.substring(0, Math.min(80, body.length())).replaceAll("\\s+", " "));
                shown++;
            } catch (Exception e) {
                // Some responses have no body (redirects, 304s)
                System.out.println("No body for: " + entry.getValue());
            }
        }

        devTools.send(Network.disable());
        driver.quit();
        System.out.println("Done.");
    }
}
*/