package seleniumtopics.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/*
   - Page Object Model — SecureAreaPage
   - Represents the Secure Area page after a successful login.
 */
public class SecureAreaPage {

    private final WebDriver     driver;
    private final WebDriverWait wait;

    // ── Locators ──────────────────────────────────────────────────
    private final By flashMessage  = By.id("flash");
    private final By logoutButton  = By.cssSelector("a.button");
    private final By pageHeading   = By.tagName("h2");

    // ── Constructor ───────────────────────────────────────────────
    public SecureAreaPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Page state ────────────────────────────────────────────────

    public boolean isLoaded() {
        return driver.getCurrentUrl().contains("/secure");
    }

    public String getFlashMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(flashMessage)).getText();
    }

    public String getHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeading)).getText();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isLogoutButtonVisible() {
        return driver.findElement(logoutButton).isDisplayed();
    }

    // ── Page actions ──────────────────────────────────────────────

    public LoginPage logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return new LoginPage(driver);
    }
}
