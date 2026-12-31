package testngtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

/*
   - TestNG @DataProvider
   - @DataProvider supplies multiple sets of test data to a @Test method.
   - The test method runs ONCE FOR EACH ROW in the data array.
   - This enables data-driven testing without duplicating test code.

   - Syntax:
        @DataProvider(name = "providerName")
        public Object[][] methodName() {
            return new Object[][] {
                { "row1_col1", "row1_col2" },
                { "row2_col1", "row2_col2" }
            };
        }

        @Test(dataProvider = "providerName")
        public void testMethod(String param1, String param2) { ... }

   - @DataProvider options:
        name           Identifier used in @Test(dataProvider="name")
        parallel=true  Run each row in a separate thread

   - Column types must match test method parameter types exactly.

   - Interview Questions:
        Q: What is @DataProvider in TestNG?
        A: An annotation that marks a method returning Object[][] as a data source.
           The @Test method is invoked once per row with that row's values as parameters.

        Q: Can a DataProvider be in a different class?
        A: Yes — use @Test(dataProvider="name", dataProviderClass=OtherClass.class)

        Q: What is the return type of a @DataProvider method?
        A: Object[][] — a 2D array where each inner array is one test invocation's arguments.

        Q: Can you run DataProvider rows in parallel?
        A: Yes — @DataProvider(name="...", parallel=true) with thread-count in testng.xml.

        Q: How is @DataProvider different from @Parameters?
        A: @Parameters reads single values from testng.xml (XML-driven).
           @DataProvider supplies multiple rows of data from Java code (code-driven).
 */
public class TestNG_3_DataProvider {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox");
        driver = new ChromeDriver(options);
        wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    // ── DataProvider 1: Login credentials ─────────────────────────
    @DataProvider(name = "loginCredentials")
    public Object[][] loginCredentials() {
        return new Object[][] {
            // { username,       password,               expectedUrlContains, expectedMsg }
            { "tomsmith",   "SuperSecretPassword!",  "/secure",           "You logged into" },
            { "wronguser",  "wrongpassword",         "/login",            "Your username is invalid!" },
            { "tomsmith",   "wrongpassword",         "/login",            "Your password is invalid!" }
        };
    }

    @Test(dataProvider = "loginCredentials",
          description  = "Data-driven login test with valid and invalid credentials")
    public void loginTest(String username, String password,
                          String expectedUrl,  String expectedMsg) {

        System.out.printf("  Testing: user='%s' pass='%s'%n", username, password);

        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button.radius")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));

        String actualUrl = driver.getCurrentUrl();
        String flashMsg  = driver.findElement(By.id("flash")).getText();

        Assert.assertTrue(actualUrl.contains(expectedUrl),
            "URL should contain '" + expectedUrl + "' but was: " + actualUrl);
        Assert.assertTrue(flashMsg.contains(expectedMsg),
            "Flash message should contain '" + expectedMsg + "' but was: " + flashMsg);

        System.out.println("  PASS — URL: " + actualUrl);
    }

    // ── DataProvider 2: Dropdown options ──────────────────────────
    @DataProvider(name = "dropdownOptions")
    public Object[][] dropdownOptions() {
        return new Object[][] {
            // { selectByType, value,      expectedText }
            { "visibleText",  "Option 1",  "Option 1" },
            { "value",        "2",         "Option 2" },
            { "index",        "1",         "Option 1" }
        };
    }

    @Test(dataProvider = "dropdownOptions",
          description  = "Data-driven dropdown selection test")
    public void dropdownTest(String selectByType, String value, String expectedText) {

        System.out.printf("  Dropdown: type='%s' value='%s'%n", selectByType, value);

        driver.get("https://the-internet.herokuapp.com/dropdown");
        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(
            driver.findElement(By.id("dropdown"))
        );

        switch (selectByType) {
            case "visibleText" -> select.selectByVisibleText(value);
            case "value"       -> select.selectByValue(value);
            case "index"       -> select.selectByIndex(Integer.parseInt(value));
        }

        String selected = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selected, expectedText,
            "Selected text should be '" + expectedText + "' but was: " + selected);

        System.out.println("  PASS — Selected: " + selected);
    }

    // ── DataProvider 3: Checkbox states ───────────────────────────
    @DataProvider(name = "checkboxIndex")
    public Object[][] checkboxIndex() {
        return new Object[][] {
            { 0 },   // first checkbox
            { 1 }    // second checkbox
        };
    }

    @Test(dataProvider = "checkboxIndex",
          description  = "Verify each checkbox can be toggled")
    public void checkboxToggleTest(int index) {

        System.out.printf("  Checkbox index: %d%n", index);

        driver.get("https://the-internet.herokuapp.com/checkboxes");
        java.util.List<org.openqa.selenium.WebElement> boxes =
            driver.findElements(By.cssSelector("input[type='checkbox']"));

        org.openqa.selenium.WebElement cb = boxes.get(index);
        boolean before = cb.isSelected();
        cb.click();
        boolean after = cb.isSelected();

        Assert.assertNotEquals(before, after,
            "Checkbox[" + index + "] state should change after click");

        System.out.printf("  PASS — checkbox[%d] toggled from %b → %b%n", index, before, after);
    }
}
