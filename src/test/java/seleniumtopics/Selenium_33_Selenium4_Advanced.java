package seleniumtopics;

//import java.net.Predicate;


/*
   - Selenium 4 Advanced: Print to PDF + HTTP Authentication (HasAuthentication)

   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   PART 1 — Print Page to PDF (driver.print)
   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   - Selenium 4 added driver.print(PrintOptions) which renders the current
     page as a PDF and returns its Base64-encoded content.
   - Only works in HEADLESS mode (Chrome and Firefox).
   - The PrintsPage interface (also called PrintsPage) exposes this method.

   - PrintOptions settings:
        setPageRanges(String)      "1-3", "1,3,5", "2-"
        setOrientation(PORTRAIT)   PORTRAIT or LANDSCAPE
        setScale(double)           0.1 to 2.0 (default 1.0)
        setBackground(boolean)     Print background graphics
        setMargin(MarginSpec)      Top/bottom/left/right in cm
        setPageSize(PageSpec)      A4, US Letter, etc.

   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   PART 2 — HTTP Authentication (HasAuthentication)
   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   - The browser's HTTP Basic Auth and Digest Auth dialogs are NOT JavaScript
     alerts — driver.switchTo().alert() does NOT work for them.
   - Selenium 4 introduced HasAuthentication interface to handle both
     Basic and Digest Auth at the browser level without a dialog.
   - Works with ChromeDriver and FirefoxDriver directly.
   - For RemoteWebDriver: wrap with new Augmenter().augment(driver) first.

   - HasAuthentication methods:
        driver.register(credentials)
        driver.register(predicate, credentials)
        UsernameAndPassword.of(user, pass)

   - Alternative (URL-based, Basic Auth only):
        driver.get("https://user:pass@the-internet.herokuapp.com/basic_auth");

   - Interview Questions:
        Q: How do you print a page to PDF in Selenium 4?
        A: Use driver.print(new PrintOptions()) — only works in headless mode.
           Returns a Pdf object; call pdf.getContent() for Base64-encoded PDF bytes.

        Q: How does Selenium 4 handle HTTP Basic Auth?
        A: Use HasAuthentication: cast the driver or augment it, then call
           register(UsernameAndPassword.of("user","pass")) before navigating.
           This registers credentials at the browser level, handling the dialog automatically.

        Q: Why can't you use switchTo().alert() for Basic Auth?
        A: The HTTP Auth dialog is a browser-level OS dialog, not a JavaScript alert.
           It is handled at the HTTP layer, not the DOM/JavaScript layer.

        Q: Does HasAuthentication work for Digest Auth?
        A: Yes — HasAuthentication handles both Basic and Digest authentication.
 */
/*
public class Selenium_40_Selenium4_Advanced {

    public static void main(String[] args) throws Exception {

        // ══════════════════════════════════════════════════════════
        //  PART 1 — Print Page to PDF
        //  Requires HEADLESS mode
        // ══════════════════════════════════════════════════════════
        System.out.println("=== PART 1: Print Page to PDF ===\n");

        ChromeOptions headlessOptions = new ChromeOptions();
        headlessOptions.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox");

        ChromeDriver headlessDriver = new ChromeDriver(headlessOptions);

        headlessDriver.get("https://the-internet.herokuapp.com/");
        System.out.println("Page loaded: " + headlessDriver.getTitle());

        // ── Default print (all pages, portrait) ──────────────────
        PrintOptions defaultPrint = new PrintOptions();
        org.openqa.selenium.print.Pdf pdf1 = headlessDriver.print(defaultPrint);

        byte[] pdfBytes1 = Base64.getDecoder().decode(pdf1.getContent());
        Path pdfPath1 = Path.of("screenshots", "page_default.pdf");
        Files.createDirectories(pdfPath1.getParent());
        Files.write(pdfPath1, pdfBytes1);
        System.out.println("Default PDF saved  : " + pdfPath1.toAbsolutePath());
        System.out.println("Default PDF size   : " + pdfBytes1.length + " bytes");

        // ── Landscape with custom scale ───────────────────────────
        PrintOptions landscapePrint = new PrintOptions();
        landscapePrint.setOrientation(PrintOptions.Orientation.LANDSCAPE);
        landscapePrint.setScale(0.8);
        landscapePrint.setBackground(true);

        org.openqa.selenium.print.Pdf pdf2 = headlessDriver.print(landscapePrint);
        byte[] pdfBytes2 = Base64.getDecoder().decode(pdf2.getContent());
        Path pdfPath2 = Path.of("screenshots", "page_landscape.pdf");
        Files.write(pdfPath2, pdfBytes2);
        System.out.println("Landscape PDF saved: " + pdfPath2.toAbsolutePath());
        System.out.println("Landscape PDF size : " + pdfBytes2.length + " bytes");

        // ── Page ranges ───────────────────────────────────────────
        PrintOptions rangedPrint = new PrintOptions();
        rangedPrint.setPageRanges("1-2");

        org.openqa.selenium.print.Pdf pdf3 = headlessDriver.print(rangedPrint);
        byte[] pdfBytes3 = Base64.getDecoder().decode(pdf3.getContent());
        Path pdfPath3 = Path.of("screenshots", "page_range_1_2.pdf");
        Files.write(pdfPath3, pdfBytes3);
        System.out.println("Range PDF saved    : " + pdfPath3.toAbsolutePath());

        headlessDriver.quit();
        System.out.println("\nPart 1 complete — 3 PDFs generated.");

        // ══════════════════════════════════════════════════════════
        //  PART 2A — HasAuthentication (Basic Auth)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== PART 2A: HasAuthentication — Basic Auth ===\n");

        ChromeDriver authDriver = new ChromeDriver(
            new ChromeOptions().addArguments("--headless=new", "--no-sandbox")
        );

        // Register credentials BEFORE navigating — applies to any matching URL
        ((org.openqa.selenium.remote.HasAuthentication) authDriver)
            .register(org.openqa.selenium.UsernameAndPassword.of("admin", "admin"));

        authDriver.get("https://the-internet.herokuapp.com/basic_auth");

        String bodyText = authDriver.findElement(By.tagName("p")).getText();
        System.out.println("Basic Auth response: " + bodyText);
        System.out.println("Basic Auth PASSED  : " + bodyText.contains("Congratulations"));

        authDriver.quit();

        // ══════════════════════════════════════════════════════════
        //  PART 2B — HasAuthentication with URI predicate
        //  Register credentials only for a specific host
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== PART 2B: HasAuthentication — URI predicate ===\n");

        ChromeDriver predicateDriver = new ChromeDriver(
            new ChromeOptions().addArguments("--headless=new", "--no-sandbox")
        );

        // Apply credentials only when the URI host matches
        ((org.openqa.selenium.remote.HasAuthentication) predicateDriver)
            .register(
                uri -> uri.getHost().equals("the-internet.herokuapp.com"),
                org.openqa.selenium.UsernameAndPassword.of("admin", "admin")
            );

        predicateDriver.get("https://the-internet.herokuapp.com/basic_auth");
        String predicateResult = predicateDriver.findElement(By.tagName("p")).getText();
        System.out.println("Predicate Auth response: " + predicateResult);
        System.out.println("Predicate Auth PASSED  : " + predicateResult.contains("Congratulations"));

        predicateDriver.quit();

        // ══════════════════════════════════════════════════════════
        //  PART 2C — Digest Auth (same API as Basic Auth)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== PART 2C: HasAuthentication — Digest Auth ===\n");

        ChromeDriver digestDriver = new ChromeDriver(
            new ChromeOptions().addArguments("--headless=new", "--no-sandbox")
        );

        // HasAuthentication handles BOTH Basic and Digest automatically
        ((org.openqa.selenium.remote.HasAuthentication) digestDriver)
            .register(org.openqa.selenium.UsernameAndPassword.of("admin", "admin"));

        digestDriver.get("https://the-internet.herokuapp.com/digest_auth");

        String digestResult = digestDriver.findElement(By.tagName("p")).getText();
        System.out.println("Digest Auth response: " + digestResult);
        System.out.println("Digest Auth PASSED  : " + digestResult.contains("Congratulations"));

        digestDriver.quit();

        // ══════════════════════════════════════════════════════════
        //  PART 2D — URL credentials (Basic Auth alternative)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== PART 2D: URL credentials (Basic Auth only) ===\n");

        ChromeDriver urlAuthDriver = new ChromeDriver(
            new ChromeOptions().addArguments("--headless=new", "--no-sandbox")
        );

        // Embed credentials directly in the URL — works ONLY for Basic Auth
        urlAuthDriver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        String urlResult = urlAuthDriver.findElement(By.tagName("p")).getText();
        System.out.println("URL Auth response: " + urlResult);
        System.out.println("URL Auth PASSED  : " + urlResult.contains("Congratulations"));

        urlAuthDriver.quit();

        System.out.println("\nAll Parts complete.");
    }
}
*/