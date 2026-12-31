package seleniumtopics.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/*
   - Page Object Model — LoginPage
   - Represents the Login page at https://the-internet.herokuapp.com/login
   - Encapsulates all locators and actions for this page.
   - Tests interact through methods, never through raw locators.
 */
public class LoginPage {

    private final WebDriver     driver;
    private final WebDriverWait wait;

    // ── Locators ──────────────────────────────────────────────────
    private final By usernameInput  = By.id("username");
    private final By passwordInput  = By.id("password");
    private final By loginButton    = By.cssSelector("button.radius");
    private final By flashMessage   = By.id("flash");
    private final By pageHeading    = By.tagName("h2");

    // ── Constructor ───────────────────────────────────────────────
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Page actions ──────────────────────────────────────────────

    public LoginPage open() {
        driver.get("https://the-internet.herokuapp.com/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        return this;
    }

    public LoginPage enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput))
            .clear();
        driver.findElement(usernameInput).sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
        return this;
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    // Convenience method: enter credentials and click login
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // ── Page state ────────────────────────────────────────────────

    public String getFlashMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(flashMessage)).getText();
    }

    public String getHeading() {
        return driver.findElement(pageHeading).getText();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isUsernameDisplayed() {
        return driver.findElement(usernameInput).isDisplayed();
    }

    public boolean isPasswordDisplayed() {
        return driver.findElement(passwordInput).isDisplayed();
    }
}
