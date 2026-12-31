package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
   - JavaScriptExecutor is an interface in Selenium used to execute JavaScript code directly in the browser within the browser using Selenium.
   - In simple terms, it allows Selenium to interact with web elements and browser functionality using JavaScript instead of traditional WebDriver commands.
                      JavascriptExecutor js = (JavascriptExecutor) driver;
                      js.executeScript("JavaScript code");
   - It is useful when normal Selenium WebDriver commands are insufficient or when you need to interact with webpage elements using JavaScript.
   - Common JavaScriptExecutor commands
            Command	                                Purpose
            executeScript()	                Executes JavaScript synchronously
            executeAsyncScript()	        Executes asynchronous JavaScript
            scrollIntoView()	            Scrolls until an element is visible
            window.scrollBy()	            Scrolls by a specified amount
            window.scrollTo()	            Scrolls to a specific page position
            click()	                        Clicks an element using JavaScript
            value	                        Enters text into an input field
            getAttribute()	                Retrieves an element attribute
            innerText	                    Retrieves visible text
            document.title	                Gets the page title
            window.location.href	        Gets the current URL
            window.open()	                Opens a new browser tab or window
            arguments[0]	                References the WebElement passed to JavaScript

   - JavaScriptExecutor vs Selenium WebDriver
        Selenium WebDriver	        JavaScriptExecutor
        click()	                    arguments[0].click()
        sendKeys()	                arguments[0].value='Text'
        getText()	                arguments[0].innerText
        getTitle()	                document.title
        getCurrentUrl()	            window.location.href
        navigate().refresh()	    history.go(0)

     -


 */
public class Selenium_20_JavaScriptExecutor
{
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

     //   A. Browser operations

                // Type casting WebDriver to JavascriptExecutor
                JavascriptExecutor js = (JavascriptExecutor) driver;

                // Open a website
                js.executeScript("window.location='https://the-internet.herokuapp.com/login'");

                // Get current URL
                String url = js.executeScript("return window.location.href").toString();
                System.out.println("Current Url: " + url);

                // Refresh the page
                js.executeScript("history.go(0)");

                // Get page title
                String title = (String) js.executeScript("return document.title");
                System.out.println("Page Title: " + title);

                // Navigate backward
                js.executeScript("window.history.back()");

                // Navigate forward
                js.executeScript("window.history.forward()");


     //   B. Web element operations

                WebElement usernameInput = driver.findElement(By.id("username"));
                js.executeScript("arguments[0].value='Raj'", usernameInput); // Enter text into an input field

                WebElement passwordInput = driver.findElement(By.id("password"));
                js.executeScript("arguments[0].value='Test@123'", passwordInput); // Enter text into an input field

                js.executeScript("arguments[0].value=''", passwordInput);        // Clear an input field

                js.executeScript("arguments[0].value='Test@123'", passwordInput); // Enter text into an input field


                WebElement button = driver.findElement(By.className("radius"));
                js.executeScript("arguments[0].click()", button);                  // Click an element

                WebElement element = driver.findElement(By.id("flash"));
                String text = js.executeScript("return arguments[0].innerText", element).toString();
                System.out.println(text);

     //   C. Scrolling operations

           // Scroll down
                js.executeScript("window.scrollBy(0,500)");

          // Scroll up
                js.executeScript("window.scrollBy(0,-500)");

          // Scroll to the bottom
                js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

          // Scroll to the top
                js.executeScript("window.scrollTo(0,0)");

         // Scroll to a specific element
                WebElement submitButton = driver.findElement((By.className("radius")));
                js.executeScript("arguments[0].scrollIntoView(true)", submitButton);



    }
}
