package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
/*
  - There are 2 types of dropdown.
    1. Single-select dropdown
                <select id="country">
                    <option value="IN">India</option>
                    <option value="US">USA</option>
                    <option value="UK">UK</option>
                </select>

             - Allows selecting only one option at a time.
             - Default behavior is single selection.
             - deselect methods are not supported.


    2. Multi-select dropdown
              <select id="country" multiple>
                <option value="IN">India</option>
                <option value="US">USA</option>
                <option value="UK">UK</option>
              </select>

            - Allows selecting multiple options.
            - HTML multiple attribute enables multiple selection.
            - Supports deselect methods.

  - Important: Selenium does not decide whether a dropdown is single or multiple. It reads the dropdown's HTML configuration.
  - Selenium provides the Select class from the org.openqa.selenium.support.ui package.
  - Select Class Methods – Quick Reference
        Method	                        Single Select	    Multi Select
        selectByVisibleText()	            Yes	                Yes
        selectByValue()	                    Yes	                Yes
        selectByIndex()	                    Yes	                Yes
        getOptions()	                    Yes	                Yes
        getAllSelectedOptions()	            Yes	                Yes
        getFirstSelectedOption()	        Yes	                Yes
        isMultiple()	                    Yes	                Yes
        deselectByVisibleText()	            ❌	                Yes
        deselectByValue()	                ❌	                Yes
        deselectByIndex()	                ❌	                Yes
        deselectAll()	                    ❌	                Yes

  - Interview point: Calling any deselect method on a single-select dropdown throws UnsupportedOperationException.
                     Reason: Single-select dropdowns do not support deselection through the Select class API.

  - Can we use the Select class for custom dropdowns?
     No. The Select class works only with HTML <select> elements.
         For custom dropdowns, use normal Selenium locators and click actions.
         Example HTML:
            <div id="countryDropdown">Select Country</div>
            <ul>
                <li>India</li>
                <li>USA</li>
                <li>UK</li>
            </ul>

        Selenium code:
             // Open dropdown
            driver.findElement(By.id("countryDropdown")).click();

            // Select option
            driver.findElement(
                By.xpath("//li[text()='India']")
            ).click();

   - How do you handle a dynamic dropdown?
     Answer:
            A dynamic dropdown loads options based on user input or another selection.
            For example, selecting a country loads its corresponding states.
                // Select country
                driver.findElement(By.id("country")).click();

                driver.findElement(
                    By.xpath("//li[text()='India']")
                ).click();

                // Wait for state dropdown
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                WebElement state = wait.until(ExpectedConditions.elementToBeClickable(By.id("state")));

                state.click();

                // Select state
                driver.findElement(
                    By.xpath("//li[text()='Delhi']")
                ).click();

     - How do you select an option without using the Select class?
        Answer:
        You can use click() on the dropdown and then click the required option.
        This approach is useful for custom dropdowns.

            // Click dropdown
            driver.findElement(By.id("country")).click();

            // Select option
            driver.findElement(
                By.xpath("//option[@value='IN']")
            ).click();

         Note: This example uses a standard HTML dropdown, but clicking options directly is generally more appropriate for custom dropdowns.

     - How do you count the total number of options in a dropdown?
        Answer: Use getOptions().size().

     - How do you select an option from a dropdown based on partial text?
       selectByVisibleText() requires an exact matching visible text. For partial text, iterate through the options and select the matching element.
           Select dropdown = new Select(driver.findElement(By.id("country")));

            for (WebElement option : dropdown.getOptions()) {

                if (option.getText().contains("Ind")) {

                    option.click();
                    break;
                }
            }



 */
public class Selenium_8_DropDown
{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select dropdown = new Select(dropdownElement);

        // Select by visible text
        dropdown.selectByVisibleText("Option 1");

        // Select by value
        dropdown.selectByValue("2");

        // Select by index
      //  dropdown.selectByIndex(1);

        // Get all options
        List<WebElement> options = dropdown.getOptions();

        System.out.println("All dropdown options:");

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        // Get first selected option
        System.out.println("Selected option: " + dropdown.getFirstSelectedOption().getText());

        // Get all selected options
        List<WebElement> selectedOptions = dropdown.getAllSelectedOptions();

        for (WebElement option : selectedOptions) {
            System.out.println("Selected: " + option.getText());
        }

        // Check multiple selection
        System.out.println("Multiple select: " + dropdown.isMultiple());

//
//        // Deselect by visible text
//        dropdown.deselectByVisibleText("Option 1");
//
//        // Deselect by value
//        dropdown.deselectByValue("selenium");
//
//        // Deselect by index
//        dropdown.deselectByIndex(2);
//
//        // Deselect all options
//        dropdown.deselectAll();


        //driver.quit();

    }
}
