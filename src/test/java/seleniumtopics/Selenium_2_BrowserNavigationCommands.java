package seleniumtopics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_2_BrowserNavigationCommands
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println("Title => " + driver.getTitle());

        driver.navigate().to("https://www.opencart.com/index.php?route=cms/demo");
        System.out.println("Title => " + driver.getTitle());

        driver.navigate().back();
        System.out.println("Title => " + driver.getTitle());

        driver.navigate().forward();
        System.out.println("Title => " + driver.getTitle());

        driver.navigate().refresh();
        System.out.println("Title => " + driver.getTitle());

    }
}
