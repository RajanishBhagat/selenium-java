package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

/*
   - File Upload in Selenium
   - Selenium handles file uploads using sendKeys() on the <input type="file"> element.
   - The sendKeys() method accepts the ABSOLUTE path of the file on the local machine.
   - This approach bypasses the OS file chooser dialog — no need to interact with it.

   - File Upload steps:
        1. Create or locate the file to upload on disk.
        2. Find the <input type="file"> element.
        3. Call sendKeys() with the absolute file path.
        4. Submit the form.
        5. Verify the upload was successful.

   - What if the file input is hidden (display:none)?
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.display='block'", fileInput);
        fileInput.sendKeys(absolutePath);

   - Important commands:
        Command                               Purpose
        Files.createTempFile()            Create a temp file programmatically
        Files.writeString(path, content)  Write content into the file
        fileInput.sendKeys(absolutePath)  Provide file path, skip OS dialog
        Files.deleteIfExists(path)        Clean up temp file after test

   - Interview Questions:
        Q: How do you upload a file in Selenium?
        A: Use sendKeys() with the absolute file path on the <input type="file">
           element. This bypasses the OS dialog entirely.

        Q: Can Selenium interact with the OS file chooser dialog?
        A: No. Selenium cannot control native OS dialogs. sendKeys() avoids
           the dialog by sending the path directly to the input element.

        Q: What if the file input is display:none?
        A: Use JavascriptExecutor to make it visible:
           js.executeScript("arguments[0].style.display='block'", fileInput);

        Q: Should you use an absolute or relative path for file upload?
        A: Always use absolute path. Relative paths may fail depending on the
           working directory of the WebDriver process.
 */
public class Selenium_14_FileUpload {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ── 1. Create a temporary file to upload ──────────────────
        Path tempFile = Files.createTempFile("selenium_upload_", ".txt");
        Files.writeString(tempFile, "Hello from Selenium File Upload Test!");
        System.out.println("Temp file created : " + tempFile.toAbsolutePath());

        // ── 2. Navigate to the upload page ───────────────────────
        driver.get("https://the-internet.herokuapp.com/upload");

        // ── 3. Locate the file input element ─────────────────────
        WebElement fileInput = driver.findElement(By.id("file-upload"));

        // ── 4. Send the absolute file path — bypasses OS dialog ───
        fileInput.sendKeys(tempFile.toAbsolutePath().toString());
        System.out.println("File selected     : " + tempFile.getFileName());

        // ── 5. Click the Upload button ───────────────────────────
        driver.findElement(By.id("file-submit")).click();

        // ── 6. Verify upload was successful ──────────────────────
        WebElement uploadedFiles = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files"))
        );
        System.out.println("Upload status     : " + driver.findElement(By.tagName("h3")).getText());
        System.out.println("Uploaded file     : " + uploadedFiles.getText());
        System.out.println("Upload successful : " + uploadedFiles.isDisplayed());

        // ── 7. Demo: upload to a hidden input using JavaScript ────
        // (Pattern — shown for reference; the page has a visible input)
        driver.get("https://the-internet.herokuapp.com/upload");
        WebElement hiddenInput = driver.findElement(By.id("file-upload"));


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files")));
        System.out.println("\n(Hidden input demo) Upload confirmed: "
            + driver.findElement(By.id("uploaded-files")).getText());

        // ── 8. Clean up temp file ─────────────────────────────────
        Files.deleteIfExists(tempFile);
        System.out.println("Temp file deleted.");

        driver.quit();
    }
}
