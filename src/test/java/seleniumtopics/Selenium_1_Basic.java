package seleniumtopics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * Traditional approach (Manual ChromeDriver) :
     Java Selenium Code => ChromeDriver (Downloaded manually and give the Path) => Chrome Browser
 * Modern approach (Selenium Manager) :
     Java Selenium Code  => Selenium Manager (Automatically detects browser and manages driver) => Chrome Browser
     Selenium Manager work :
          Selenium Manager performs these operations:
                1. Checks whether Chrome is installed.
                2. Identifies the installed Chrome version.
                3. Checks whether a compatible ChromeDriver is available.
                4. Downloads the appropriate ChromeDriver if required.
                5. Configures the driver automatically.
                6. Launches Chrome.
      In Mac/windows it downloads in your system folder:  ~/.cache/selenium/

         Understand the evolution :
            1. Before WebDriverManager
               Manual ChromeDriver download and configuration.
                    Chrome
                    System.setProperty("webdriver.chrome.driver","C:\\Users\\Raj\\Downloads\\chromedriver-win64\\chromedriver.exe");
                    WebDriver driver = new ChromeDriver();

                    Firefox
                    System.setProperty("webdriver.gecko.driver","C:\\Users\\Raj\\Downloads\\geckodriver-v0.36.0-win64\\geckodriver.exe");
                    WebDriver driver = new FirefoxDriver();

                    Microsoft Edge
                    System.setProperty("webdriver.edge.driver","C:\\Users\\Raj\\Downloads\\edgedriver-win64\\msedgedriver.exe");
                    WebDriver driver = new EdgeDriver();

                    Safari (macOS only)
                    // No System.setProperty() required : Safari has its own built-in SafariDriver.
                    WebDriver driver = new SafariDriver();

            2. WebDriverManager introduced (2015) : WebDriverManager is the class
               Automatic driver download and configuration through an external library.
               * WebDriverManager.chromedriver().setup();
                 WebDriver driver = new ChromeDriver();

               * WebDriverManager.firefoxdriver().setup();
                 WebDriver driver = new FirefoxDriver();

               * WebDriverManager.edgedriver().setup();
                 WebDriver driver = new EdgeDriver();

               * Safari(for mac) :  Safari is different. You don't need WebDriverManager or a separate driver download.
                 WebDriver driver = new SafariDriver();


               Also need to add dependency in pom
                <dependency>
                    <groupId>io.github.bonigarcia</groupId>
                    <artifactId>webdrivermanager</artifactId>
                    <version>6.3.3</version>
                </dependency>

              - WebDriverManager is a utility class used to manage browser driver executables.
              - chromedriver(), firefoxdriver(), and edgedriver() are static methods that return browser-specific WebDriverManager instances for Chrome, Firefox, and Edge, respectively.
              - setup() – Instance method that downloads (if needed) and configures the respective browser driver executable

            3. Selenium Manager introduced (Selenium 4.6, 2022)
               Built-in automatic driver management.
               WebDriver driver = new ChromeDriver();

  * Interview point:
     - WebDriver is an interface implemented by browser-specific driver classes, whereas WebDriverManager is a utility class used to manage browser driver executables.
     - ChromeDriver, FirefoxDriver, EdgeDriver, and SafariDriver are all classes that implement the WebDriver interface.
     - chromedriver(), firefoxdriver(), and edgedriver() are static methods that return browser-specific WebDriverManager instances for Chrome, Firefox, and Edge, respectively.
     - setup() – Instance method that downloads (if needed) and configures the respective browser driver executable
 */

public class Selenium_1_Basic
{
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/"); // Opens a website
        System.out.println("Title => " + driver.getTitle());        // Gets the page title
        System.out.println("Current URL => " + driver.getCurrentUrl()); // Gets the current URL
        System.out.println("Page Source => " + driver.getPageSource()); // Gets the page source
        // driver.close(); // Closes the current browser window
        driver.quit();  // Closes all browser windows and ends the WebDriver session

    }
}
