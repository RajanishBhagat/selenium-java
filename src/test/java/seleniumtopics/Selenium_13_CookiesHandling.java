package seleniumtopics;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

/*
   - Selenium provides cookie commands to create, retrieve, add, delete, and manage browser cookies.
   - Important Selenium Cookie Commands
        Command	                    Purpose
        getCookies()            	Retrieves all cookies.
        getCookieNamed()        	Retrieves a cookie using its name.
        addCookie()	                Adds a new cookie to the browser.
        deleteCookie()          	Deletes a specific cookie.
        deleteCookieNamed()     	Deletes a cookie using its name.
        deleteAllCookies()	        Deletes all browser cookies.

       EXAMPLE :
             Cookie cookie = driver.manage().getCookieNamed("session_id");
             System.out.println("Cookie: " + cookie);

   - Important notes:
        - Import org.openqa.selenium.Cookie.
        - Navigate to the relevant domain before adding cookies.
        - getCookieNamed() can return null if the cookie does not exist.
        - Cookies are useful for session management and authentication testing.


   - Important Interview Points
        Question	                                        Answer
        What is a cookie?	                                A small piece of data stored by the browser for a website.
        Can Selenium create cookies?                	    Yes, using addCookie().
        Can Selenium retrieve cookies?	                    Yes, using getCookies() and getCookieNamed().
        Can Selenium delete cookies?	                    Yes, using deleteCookie() and deleteCookieNamed().
        Can Selenium access cookies from another domain?	No, cookies are restricted by the current browsing context and domain rules.
        When can we add cookies?	                        After navigating to the relevant domain.
        What is the difference between deleteCookie() and deleteCookieNamed()?	One accepts a Cookie object; the other accepts a cookie name.


 */
public class Selenium_13_CookiesHandling
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();

        driver.get("https://example.com");

        // Add New cookie
        Cookie cookie = new Cookie("username", "Raj");

        driver.manage().addCookie(cookie);

        // Get all cookies
        Set<Cookie> cookies = driver.manage().getCookies();

        for(Cookie c : cookies)
        {
            System.out.println(c);
        }

        // Get cookie by name
        Cookie getCookie = driver.manage().getCookieNamed("username");

        System.out.println("Cookie Name: " + getCookie.getName());

        System.out.println("Cookie Value: " + getCookie.getValue());

        System.out.println("Domain: " + cookie.getDomain());

        System.out.println("Path: " + cookie.getPath());

        System.out.println("Expiry: " + cookie.getExpiry());

        System.out.println("Secure: " + cookie.isSecure());

        System.out.println("HTTP Only: " + cookie.isHttpOnly());

        System.out.println("SameSite: " + cookie.getSameSite());

        // Delete specific cookie
        driver.manage().deleteCookieNamed("username");

        // Delete all cookies
        driver.manage().deleteAllCookies();

        // Close browser
        driver.quit();
    }
}
