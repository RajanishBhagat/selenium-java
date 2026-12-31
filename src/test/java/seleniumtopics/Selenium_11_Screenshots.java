package seleniumtopics;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
  - Selenium provides screenshot functionality to capture screenshots of the browser, webpage, and individual web elements.
  - Important Selenium Screenshot Commands
        Command	                            Purpose
        getScreenshotAs()	                Captures a screenshot.
        OutputType.FILE	                    Saves the screenshot as a file.
        OutputType.BYTES	                Returns the screenshot as a byte array.
        OutputType.BASE64	                Returns the screenshot as a Base64 encoded string.
        TakesScreenshot	                    Interface used to capture screenshots.


   - Capture Screenshot of a Specific Web Element (Purpose: Captures only the specified web element instead of the entire viewport.)

            WebElement logo = driver.findElement(By.id("logo"));
            File screenshot = logo.getScreenshotAs(OutputType.FILE);
            File destination = new File("screenshots/logo.png");
            Files.copy(screenshot.toPath(), destination.toPath());

   - Important Interview Points
        Question	                                            Answer
        Which interface is used for screenshots?            	TakesScreenshot
        Which method captures screenshots?	                    getScreenshotAs()
        Which output type saves a screenshot as a file?	        OutputType.FILE
        Can Selenium capture element screenshots?	            Yes, using WebElement.getScreenshotAs().
        Can Selenium return screenshots as bytes?	            Yes, using OutputType.BYTES.
        Can Selenium return screenshots as Base64?	            Yes, using OutputType.BASE64.
        Does Selenium capture the entire webpage or viewport?	Standard WebDriver screenshots capture the visible viewport, not necessarily the entire scrollable page.

   -

   - mkdir()	Creates a single directory.
   - mkdirs()	Creates the directory along with any missing parent directories.
 */
public class Selenium_11_Screenshots
{
    public static void main(String[] args) throws Exception
    {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.google.com");

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Capture browser screenshot : TakesScreenshot and OutputType is a interface from org.openqa.selenium

        TakesScreenshot ts = (TakesScreenshot) driver;

        File screenshot = ts.getScreenshotAs(OutputType.FILE);


        File destination = new File("screenshots/" + timestamp +"_homepage.png");

        destination.getParentFile().mkdirs();  // Gets the parent folder (screenshots) and Creates the folder if it does not exist.

        Files.copy(screenshot.toPath(), destination.toPath());

        System.out.println("Screenshot captured successfully!");

        // Capture specific element screenshot
        WebElement searchBox = driver.findElement(By.name("q"));

        File elementScreenshot = searchBox.getScreenshotAs(OutputType.FILE);

        File elementDestination = new File("screenshots/"+ timestamp +"_searchbox.png");

        Files.copy(elementScreenshot.toPath(), elementDestination.toPath());

       // driver.quit();
    }
}
