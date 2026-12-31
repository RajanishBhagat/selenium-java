package seleniumtopics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/*
  - What is an alert in Selenium?
    An alert is a JavaScript browser dialog used to display messages, request confirmation, or accept user input.
            Common types:
            - JavaScript Alert
            - JavaScript Confirmation
            - JavaScript Prompt

  - Selenium Alert Commands – Complete Java Examples
     Selenium handles JavaScript alerts, confirmation dialogs, and prompt dialogs using the Alert interface (import org.openqa.selenium.Alert;).
  - Alert Interface Methods
        Method	                        Purpose
        accept()	                    Click OK
        dismiss()	                    Click Cancel
        getText()	                    Retrieve alert message
        sendKeys()	                    Enter text into prompt alert
        driver.switchTo().alert()	    Switch WebDriver focus to alert
  - Handling Alerts with Explicit Wait
                import org.openqa.selenium.support.ui.ExpectedConditions;
                import org.openqa.selenium.support.ui.WebDriverWait;
                import java.time.Duration;

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                Alert alert = wait.until( ExpectedConditions.alertIsPresent() );
                System.out.println(alert.getText());
                alert.accept();

  - Handling Alert When It May Not Appear
            try {
            Alert alert = driver.switchTo().alert();
            System.out.println(alert.getText());
            alert.accept();
            } catch (org.openqa.selenium.NoAlertPresentException e) {
                System.out.println("No alert present");
            }

  - Interview tip: JavaScript alerts are browser dialogs, not HTML elements. You must switch to the alert using driver.switchTo().alert() before interacting with it.

  - What exception occurs if you switch to an alert when no alert exists? => NoAlertPresentException
  - Can Selenium handle alerts without switching to them?
      No, You must switch the WebDriver focus to the alert before interacting with it.

  - How do you handle an alert when clicking a button triggers it?
            driver.findElement(By.id("alertButton")).click();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until( ExpectedConditions.alertIsPresent());
            String message = alert.getText();
            System.out.println(message);
            alert.accept();

  -
 */
public class Selenium_6_Alerts
{
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // JavaScript Alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = driver.switchTo().alert();

        System.out.println("Alert Message: " + alert.getText());

        // Click OK
        alert.accept();

        // JavaScript Confirmation
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        alert = driver.switchTo().alert();

        System.out.println("Confirm Message: " + alert.getText());

        // Click Cancel
        alert.dismiss();

        // JavaScript Prompt
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        alert = driver.switchTo().alert();

        System.out.println("Prompt Message: " + alert.getText());

        // Enter text
        alert.sendKeys("Hello Selenium");

        // Click OK
        alert.accept();

        driver.quit();
    }
}
