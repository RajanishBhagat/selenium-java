package seleniumtopics;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
   - Selenium provides browser window commands to control the browser's size, position, and display mode.
   - Important Browser Window Commands
            Command	                Purpose
            maximize()	            Maximizes the browser window.
            minimize()	            Minimizes the browser window.
            fullscreen()        	Opens the browser in fullscreen mode.
            getSize()	            Gets the browser window size.
            setSize()	            Sets the browser window size.
            getPosition()       	Gets the browser window position.
            setPosition()	        Sets the browser window position.
            getRect()	            Gets the browser window size and position.
            setRect()	            Sets the browser window size and position.


 */
public class Selenium_12_BrowserWindowCommands
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        // Maximize browser
        driver.manage().window().maximize();

        // Minimize browser
        driver.manage().window().minimize();

        // Fullscreen browser
        driver.manage().window().fullscreen();

        // Get window size
        Dimension size = driver.manage().window().getSize();

        System.out.println("Width: " + size.getWidth());
        System.out.println("Height: " + size.getHeight());

        // Set window size
        driver.manage().window().setSize(new Dimension(1024, 768));

        // Get window position
        Point position = driver.manage().window().getPosition();

        System.out.println("X: " + position.getX());
        System.out.println("Y: " + position.getY());

        // Set window position
        driver.manage().window().setPosition(new Point(100, 100));


        // Close browser
        driver.quit();
    }
}
