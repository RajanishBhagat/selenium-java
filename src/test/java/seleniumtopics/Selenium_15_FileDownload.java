package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
   - File Download in Selenium
   - Selenium cannot interact with the OS save dialog directly.
   - Solution: Configure ChromeOptions to set a custom download directory
     and suppress the download prompt before creating the driver.
   - After clicking the download link, verify the file exists on disk.

   - Steps:
        1. Set Chrome download preferences via ChromeOptions.
        2. Create ChromeDriver with those options.
        3. Navigate to the page and click the download link.
        4. Wait until the file appears in the download directory.
        5. Verify the file exists and has a size greater than 0.

   - Chrome download preferences:
        Key                                   Purpose
        download.default_directory        Custom folder for downloads
        download.prompt_for_download      false  = no Save As dialog
        safebrowsing.enabled              true   = prevents Chrome blocking

   - Chrome writes a .crdownload partial file while downloading.
     Always wait until the .crdownload file disappears before asserting.

   - Interview Questions:
        Q: How do you automate file downloads in Selenium?
        A: Set ChromeOptions prefs to disable the save dialog and specify a
           download directory, click the link, then verify the file on disk.

        Q: Why can't Selenium click the OS Save dialog?
        A: OS-native dialogs are outside the browser DOM; WebDriver has no
           access to them.

        Q: How do you verify a file was downloaded successfully?
        A: Use Files.exists(path) and Files.size(path) > 0 and confirm
           no .crdownload partial file remains.
 */
public class Selenium_15_FileDownload {

    public static void main(String[] args) throws Exception {

        // ── 1. download path ──────────────
        Path downloadDir = Paths.get("/Users/rajanish.bhagat/Downloads/autodownload");
        // Create directory if it does not exist
        Files.createDirectories(downloadDir);

        // ── 2. Configure Chrome to download without dialog ────────
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory",downloadDir.toString());
        prefs.put("download.prompt_for_download", false);
        prefs.put("safebrowsing.enabled",         true);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // ── 3. Navigate to the download page ─────────────────────
        driver.get("https://the-internet.herokuapp.com/download");

        // ── 4. List available files ───────────────────────────────
        List<WebElement> links = driver.findElements(By.cssSelector(".example a"));
        System.out.println("Files available to download:");
        links.forEach(l -> System.out.println("  - " + l.getText()));

        if (links.isEmpty()) {
            System.out.println("No download links found.");
            driver.quit();
            return;
        }

        // ── 5. Click the first file link ──────────────────────────
        WebElement firstLink = links.get(0);
        String fileName = firstLink.getText().trim();
        System.out.println("\nDownloading : " + fileName);
        firstLink.click();

        // ── 6. Wait until download finishes ──────────────────────
            // Chrome writes fileName.crdownload while in progress;
            // it disappears once the download completes.
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(d -> {
                Path file        = downloadDir.resolve(fileName);
                Path partialFile = downloadDir.resolve(fileName + ".crdownload");
                try {
                    return Files.exists(file)
                        && Files.size(file) > 0
                        && !Files.exists(partialFile);
                } catch (Exception e) {
                    return false;
                }
            });

        // ── 7. Verify the downloaded file ─────────────────────────
        Path downloaded = downloadDir.resolve(fileName);
        System.out.println("\nDownload complete!");
        System.out.println("File path  : " + downloaded.toAbsolutePath());
        System.out.println("File size  : " + Files.size(downloaded) + " bytes");
        System.out.println("File exists: " + Files.exists(downloaded));

        driver.quit();
    }
}
