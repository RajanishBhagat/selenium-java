package seleniumtopics;

/*
   1. By.id()  >> Purpose: Identifies an element using its unique ID attribute.
         - driver.findElement(By.id("username"));
   2. By.name() >> Purpose: Identifies an element using its name attribute.
         - driver.findElement(By.name("email"));
   3. By.className() >> Purpose: Identifies an element using its class attribute.
         - driver.findElement(By.className("login"));
   4. By.tagName()   >> Purpose: Identifies an element using its HTML tag name.
         - driver.findElement(By.tagName("input"));
   5. By.linkText()  >> Purpose: Identifies a hyperlink using its complete visible text.
         - driver.findElement(By.linkText("Sign In"));
   6. By.partialLinkText() >> Purpose: Identifies a hyperlink using a portion of its visible text.
         - driver.findElement(By.partialLinkText("Sign"));
   7. By.cssSelector()  >> Purpose: Identifies an element using CSS selector syntax.
         - driver.findElement(By.cssSelector("#username"));
          Some common CSS selectors:
                CSS Selector         	Meaning
                #username           	ID
                .login	                Class
                input	                Tag name
                input[name='email']	    Tag + attribute
                input#username	        Tag + ID
                input.login	            Tag + class
   8. By.xpath()  >> Purpose: Identifies an element using XPath expressions.
          - driver.findElement(By.xpath("//input[@id='username']"));
          Some common XPath examples:
                XPath	                            Meaning
                //input	                            Find input elements
                //*[@id='username']	                Any element with ID username
                //input[@name='email']	            Input with name email
                //a[text()='Sign In']	            Link with exact text
                //a[contains(text(),'Sign')]	    Link containing Sign
                //input[@type='text']	            Input with type text

   9.
 */
public class Selenium_3_BasicLocators
{

}
