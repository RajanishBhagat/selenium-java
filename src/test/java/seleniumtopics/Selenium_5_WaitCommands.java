package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

/*
  - In Selenium, Wait Commands are used to pause test execution until a specific condition is met, such as an element becoming visible, clickable, or available.
        Selenium provides 3 main types of waits:
        1. Implicit Wait
        2. Explicit Wait
        3. Fluent Wait
  - Implicit Wait
        Purpose: Tells Selenium to wait for a specified time while locating an element before throwing NoSuchElementException.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

                 {
                     WebDriver driver = new ChromeDriver();

                    // Set implicit wait
                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

                    driver.get("https://www.google.com");

                    // Selenium waits up to 10 seconds for the element
                    driver.findElement(By.name("q")).sendKeys("Selenium");

                    driver.quit();
                 }
        Key Points:
            - Applies globally to element location commands.
            - Waits up to the specified time.
            - Proceeds immediately if the element is found.
            - Does not wait for conditions such as clickability or visibility.

   - Explicit Wait
         Purpose: Waits until a specific condition is satisfied before proceeding with the next statement.
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));

               {
                    WebDriver driver = new ChromeDriver();
                    driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

                    driver.findElement(By.tagName("button")).click();

                    // Create explicit wait
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                    // Wait until the element becomes visible
                    WebElement message = wait.until(
                            ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
                    );

                    System.out.println(message.getText());
                    driver.quit();
               }

        Important ExpectedConditions methods
            Method	                              Purpose
            visibilityOfElementLocated()	        Waits until an element is visible
            elementToBeClickable()	                Waits until an element is visible and enabled
            presenceOfElementLocated()          	Waits until an element is present in the DOM
            invisibilityOfElementLocated()	        Waits until an element becomes invisible or is removed
            titleIs()	                            Waits until the page title matches the expected title
            urlToBe()	                            Waits until the URL matches the expected URL
            alertIsPresent()	                    Waits until an alert appears
            frameToBeAvailableAndSwitchToIt()	    Waits for a frame and switches to it
            textToBePresentInElement()	            Waits until an element contains specific text
            numberOfElementsToBe()	                Waits until the expected number of elements is present

   - Fluent Wait
        Purpose: Waits for a specific condition with a configurable polling interval and the option to ignore specified exceptions.
        Syntax :
                Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);


   - Difference Between Implicit, Explicit and Fluent Wait
        Feature	            Implicit Wait	           Explicit Wait	                    Fluent Wait
        Scope	            Global	                   Specific condition	                Specific condition
        Condition-based 	No	                       Yes	                                Yes
        Polling interval	Not configurable	       Default polling(500ms)	            Configurable
        Ignore exceptions	No custom configuration	   Limited through condition handling	Yes
        Custom condition	No	                       Through until()	                    Through until()
        Best suited         for	Element location	   Specific element conditions	        Dynamic elements with custom polling

   - Important Interview Points
        1. Can we use implicit and explicit waits together? => Yes, but it is not recommended because it can lead to unpredictable wait times.
        2. Which wait is condition-based? => Explicit Wait and Fluent Wait.
        3. Which wait supports polling configuration? => Fluent Wait.
        4. Which wait is best for dynamic elements? => Explicit Wait or Fluent Wait, depending on the requirement.
        5. Does Thread.sleep() check element conditions? => No, it always waits for the specified duration.
        6. What happens if the condition is not met within the timeout? => Selenium throws TimeoutException.

   - Important Selenium Wait Methods
            Command	                     Purpose
            implicitlyWait()	      Sets the implicit wait duration
            new WebDriverWait()	      Creates an explicit wait
            new FluentWait<>()	      Creates a fluent wait
            until()	                  Waits until a condition is satisfied
            withTimeout()	          Sets the maximum wait duration
            pollingEvery()	          Sets how frequently the condition is checked
            ignoring()	              Specifies exceptions to ignore
            Thread.sleep()	          Pauses execution for a fixed duration

       Note: implicitlyWait() is configured through driver.manage().timeouts(),
             while withTimeout(), pollingEvery(), and ignoring() are commonly used with FluentWait.

 */
public class Selenium_5_WaitCommands
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        driver.findElement(By.tagName("button")).click();

        // Create Fluent Wait
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);

        // Wait until the element is visible
        WebElement message = wait.until(d ->
        {
            WebElement element = d.findElement(By.id("finish"));

            if (element.isDisplayed())
            {
                return element;
            }

            return null;
        });

        System.out.println(message.getText());

        driver.quit();
    }
}
