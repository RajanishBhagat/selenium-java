package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/*
   - Date Picker Handling in Selenium WebDriver
   - Date pickers (calendar widgets) come in two main types:
        1. HTML5 native  : <input type="date"> — handled with sendKeys()
        2. JS calendar   : jQuery UI / Bootstrap / custom widgets — handled by clicking

   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   TYPE 1 — HTML5 Native <input type="date">
   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   - The browser renders a native date picker widget for <input type="date">.
   - Selenium can bypass the visual widget entirely using sendKeys().
   - Date format for sendKeys() depends on the OS:
        Windows / Linux : MM/dd/yyyy  → "12/25/2024"
        macOS           : MM/dd/yyyy  → "12/25/2024"
        ISO format      : yyyy-MM-dd  → "2024-12-25" (via JavascriptExecutor)

   TYPE 2 — JavaScript Calendar Widget (e.g. jQuery UI Datepicker)
   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   - Click the input / calendar icon to open the calendar.
   - Navigate to the correct MONTH and YEAR using Prev/Next buttons.
   - Click the target DAY number.
   - Verify the selected date appears in the input field.

   - Approach comparison:
        Approach                        When to use
        sendKeys(date)              Native HTML5 input or text input that accepts date
        JS setAttribute             When sendKeys doesn't work (read-only, masked input)
        Click calendar              To test the actual calendar widget UI
        Keys.chord (clear+type)     When field has existing value that blocks sendKeys

   - Interview Questions:
        Q: How do you handle a date picker in Selenium?
        A: It depends on the type:
           1. HTML5 <input type="date">  → use sendKeys("MM/dd/yyyy") or
              JavascriptExecutor to set the value attribute.
           2. JS calendar widget → click the input to open it, navigate to the
              correct month using Prev/Next buttons, then click the day number.

        Q: What format does sendKeys() expect for <input type="date">?
        A: On most systems: "MM/dd/yyyy" (e.g., "12/25/2024").
           Alternatively use JS: js.executeScript("arguments[0].value='2024-12-25'", el)
           which always uses ISO format YYYY-MM-DD.

        Q: How do you navigate to a specific month in a jQuery datepicker?
        A: Check the displayed month heading, then click the Prev button in a loop
           until the heading shows the target month and year.

        Q: How do you select a specific day in a calendar?
        A: Use XPath: //a[normalize-space()='25'] inside the calendar table,
           or //td[not(contains(@class,'disabled'))][normalize-space()='25']
           to avoid selecting disabled (grayed-out) days.
 */
public class Selenium_37_DatePicker {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // ══════════════════════════════════════════════════════════
        //  APPROACH 1 — HTML5 <input type="date"> via sendKeys()
        //  Practice: inject a date input on the-internet.herokuapp.com
        // ══════════════════════════════════════════════════════════
        System.out.println("=== APPROACH 1: HTML5 <input type='date'> via sendKeys() ===\n");

        driver.get("https://the-internet.herokuapp.com/");

        // Inject an HTML5 date input into the page for demonstration
        js.executeScript(
            "var input = document.createElement('input');" +
            "input.type = 'date';" +
            "input.id   = 'demoDate';" +
            "document.body.appendChild(input);"
        );

        WebElement dateInput = driver.findElement(By.id("demoDate"));

        // ── Method A: sendKeys with MM/dd/yyyy format ─────────────
        // This is the most common format on macOS and Windows
        dateInput.sendKeys("12/25/2024");
        System.out.println("After sendKeys('12/25/2024') value: "
            + dateInput.getDomProperty("value"));   // yyyy-MM-dd format in DOM

        // ── Method B: JavascriptExecutor — always uses ISO yyyy-MM-dd ──
        dateInput.clear();
        js.executeScript("arguments[0].value = '2024-12-25'", dateInput);
        System.out.println("After JS set value '2024-12-25' : "
            + dateInput.getDomProperty("value"));

        // ── Method C: Keys.chord to clear + type ─────────────────
        // Useful when field already has a value that blocks sendKeys
        dateInput.click();
        dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        dateInput.sendKeys("01/15/2025");
        System.out.println("After Keys.chord clear + sendKeys: "
            + dateInput.getDomProperty("value"));

        // ══════════════════════════════════════════════════════════
        //  APPROACH 2 — jQuery UI Datepicker widget
        //  Navigate month + click target day
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== APPROACH 2: jQuery UI Datepicker widget ===\n");

        driver.get("https://jqueryui.com/datepicker/");

        // Switch into the demo iframe on jqueryui.com
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
            By.cssSelector(".demo-frame"))
        );

        // Target date to select
        String targetMonth = "December";
        String targetYear  = "2024";
        String targetDay   = "25";

        // 1. Click the date input to open the calendar
        WebElement calInput = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("datepicker"))
        );
        calInput.click();
        System.out.println("Calendar opened.");

        // 2. Navigate to target month / year using Prev button
        int maxClicks = 24;   // safety limit
        for (int i = 0; i < maxClicks; i++) {
            String currentMonthYear = driver.findElement(
                By.cssSelector(".ui-datepicker-title")
            ).getText();
            System.out.println("  Current: " + currentMonthYear);

            if (currentMonthYear.contains(targetMonth)
                    && currentMonthYear.contains(targetYear)) {
                System.out.println("  Reached target: " + currentMonthYear);
                break;
            }

            // Click Next or Prev based on comparison
            String[] parts = currentMonthYear.split(" ");
            String  curMonth = parts[0];
            int     curYear  = Integer.parseInt(parts[1]);
            int     tgtYear  = Integer.parseInt(targetYear);

            int monthOrder  = getMonthOrder(curMonth);
            int targetOrder = getMonthOrder(targetMonth);

            boolean goForward = (curYear < tgtYear)
                || (curYear == tgtYear && monthOrder < targetOrder);

            if (goForward) {
                driver.findElement(By.cssSelector(".ui-datepicker-next")).click();
            } else {
                driver.findElement(By.cssSelector(".ui-datepicker-prev")).click();
            }

            Thread.sleep(300);
        }

        // 3. Click the target day — avoid disabled (grayed) dates
        List<WebElement> days = driver.findElements(
            By.xpath("//table[contains(@class,'ui-datepicker-calendar')]"
                + "//td[not(contains(@class,'ui-datepicker-unselectable'))]"
                + "/a[normalize-space()='" + targetDay + "']")
        );

        if (!days.isEmpty()) {
            days.get(0).click();
            System.out.println("Clicked day: " + targetDay);
        } else {
            System.out.println("Day " + targetDay + " not found (may be disabled).");
        }

        // 4. Verify the selected date in the input field
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
            By.cssSelector(".demo-frame"))
        );

        String selectedDate = driver.findElement(By.id("datepicker"))
                                    .getAttribute("value");
        System.out.println("Selected date in input : " + selectedDate);

        driver.switchTo().defaultContent();

        // ══════════════════════════════════════════════════════════
        //  APPROACH 3 — sendKeys() on a plain text date input
        //  Some apps use <input type="text"> with a JS-enhanced calendar
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== APPROACH 3: Plain text input date field ===\n");

        driver.get("https://the-internet.herokuapp.com/");

        // Inject a plain text input that accepts a date string
        js.executeScript(
            "var inp = document.createElement('input');" +
            "inp.type = 'text';" +
            "inp.id   = 'textDate';" +
            "inp.placeholder = 'dd/MM/yyyy';" +
            "document.body.appendChild(inp);"
        );

        WebElement textDateInput = driver.findElement(By.id("textDate"));

        // Simply type the date — always works for plain text inputs
        textDateInput.clear();
        textDateInput.sendKeys("25/12/2024");
        System.out.println("Text date input value: "
            + textDateInput.getDomProperty("value"));

        // ══════════════════════════════════════════════════════════
        //  APPROACH 4 — JavascriptExecutor setAttribute
        //  Useful when sendKeys is blocked (read-only or masked input)
        // ══════════════════════════════════════════════════════════
        System.out.println("\n=== APPROACH 4: JS setAttribute for read-only date input ===\n");

        driver.get("https://the-internet.herokuapp.com/");

        // Inject a read-only date input
        js.executeScript(
            "var ro = document.createElement('input');" +
            "ro.type     = 'date';" +
            "ro.id       = 'readOnlyDate';" +
            "ro.readOnly = true;" +
            "document.body.appendChild(ro);"
        );

        WebElement readOnlyDate = driver.findElement(By.id("readOnlyDate"));

        // sendKeys won't work on a read-only input — use JS instead
        js.executeScript(
            "arguments[0].removeAttribute('readonly');" +   // 1. remove readonly
            "arguments[0].value = '2025-06-15';",           // 2. set value (ISO format)
            readOnlyDate
        );
        System.out.println("Read-only date after JS: "
            + readOnlyDate.getDomProperty("value"));

        // Trigger change event so JS listeners pick up the new value
        js.executeScript(
            "arguments[0].dispatchEvent(new Event('change', {bubbles:true}))",
            readOnlyDate
        );
        System.out.println("Change event dispatched.");

        driver.quit();
    }

    // ── Helper: convert month name to ordinal ─────────────────────
    private static int getMonthOrder(String month) {
        return switch (month.toLowerCase()) {
            case "january"   -> 1;
            case "february"  -> 2;
            case "march"     -> 3;
            case "april"     -> 4;
            case "may"       -> 5;
            case "june"      -> 6;
            case "july"      -> 7;
            case "august"    -> 8;
            case "september" -> 9;
            case "october"   -> 10;
            case "november"  -> 11;
            case "december"  -> 12;
            default          -> 0;
        };
    }
}
