package seleniumtopics;

/*
   - Selenium provides the Actions class to perform advanced keyboard and mouse interactions such as right-click, double-click, drag-and-drop, hover, key press and key release.
   - Important Keyboard and Mouse Actions
            Command	                        Purpose
            click()	                    Performs a left mouse click.
            doubleClick()               Performs a double-click.
            contextClick()          	Performs a right-click.
            moveToElement()	            Moves the mouse to an element (hover).
            clickAndHold()	            Clicks and holds an element.
            release()	                Releases the mouse button.
            dragAndDrop()	            Drags an element and drops it onto another element.
            dragAndDropBy()	            Drags an element by X and Y offsets.
            sendKeys()	                Sends keyboard input.
            keyDown()	                Presses and holds a keyboard key.
            keyUp()	                    Releases a keyboard key.
            build()	                    Builds a composite action sequence.
            perform()	                Executes the action.

    - Mouse Left Click : Performs a left mouse click on an element. (means normal click)
            Actions actions = new Actions(driver);
            WebElement button = driver.findElement(By.id("submit"));
            actions.click(button).perform();

    - Mouse Double Click : Performs a double-click on an element.
              Actions actions = new Actions(driver);
              WebElement element = driver.findElement(By.id("button"));
              actions.doubleClick(element).perform();

    - Mouse Right Click (Context Click) : Purpose: Performs a right-click on an element.
            Actions actions = new Actions(driver);
            WebElement element = driver.findElement(By.id("button"));
            actions.contextClick(element).perform();

    - Mouse Hover  : Purpose: Moves the mouse pointer over an element.
            Actions actions = new Actions(driver);
            WebElement menu = driver.findElement(By.id("menu"));
            actions.moveToElement(menu).perform();

    - Drag and Drop - Purpose: Drags an element and drops it onto another element.
            Actions actions = new Actions(driver);
            WebElement source = driver.findElement(By.id("source"));
            WebElement target = driver.findElement(By.id("target"));
            actions.dragAndDrop(source, target).perform();

     - Drag and Drop by Offset - Purpose: Drags an element by 100 pixels horizontally and 50 pixels vertically.
             Actions actions = new Actions(driver);
             WebElement element = driver.findElement(By.id("source"));
             actions.dragAndDropBy(element, 100, 50).perform();

     - Click and Hold - Purpose: Clicks and holds the mouse button on an element.
            Actions actions = new Actions(driver);
            WebElement element = driver.findElement(By.id("button"));
            actions.clickAndHold(element).perform();

     - Release Mouse Button - Purpose: Releases a previously held mouse button.
              Actions actions = new Actions(driver);
                actions.release().perform();

     Keyboard Actions Code Examples
         - Type Text Using Actions - Purpose: Types text into a web element.
                Actions actions = new Actions(driver);
                WebElement searchBox = driver.findElement(By.name("q"));
                actions.sendKeys(searchBox, "Hello Selenium").perform();

         - Press ENTER - Purpose: Presses the ENTER key.
                Actions actions = new Actions(driver);
                actions.sendKeys(Keys.ENTER).perform();

         - Press TAB - Purpose: Moves focus to the next focusable element.
                Actions actions = new Actions(driver);
                actions.sendKeys(Keys.TAB).perform();

         - Select All Text (CTRL + A) - Purpose: Selects all text using CTRL + A.
              Actions actions = new Actions(driver);
              actions.sendKeys(Keys.CONTROL, "a").perform();

         - Copy Text (CTRL + C) and (CTRL + V)- Purpose: Copies the selected text.
              Actions actions = new Actions(driver);
              actions.sendKeys(Keys.CONTROL, "c").perform();
              actions.sendKeys(Keys.CONTROL, "v").perform();

         - Press BACKSPACE => actions.sendKeys(Keys.BACK_SPACE).perform();
         - Press DELETE    => actions.sendKeys(Keys.DELETE).perform();


    - Important Keyboard and Mouse Methods – Quick Revision
                Selenium Command	            Purpose
                Keys.ENTER	                    Presses Enter
                Keys.TAB	                    Presses Tab
                Keys.ESCAPE	                    Presses Escape
                Keys.BACK_SPACE	                Presses Backspace
                Keys.DELETE	                    Presses Delete
                Keys.ARROW_UP	                Moves cursor up
                Keys.ARROW_DOWN	                Moves cursor down
                Keys.ARROW_LEFT	                Moves cursor left
                Keys.ARROW_RIGHT	            Moves cursor right
                Keys.CONTROL	                Control key
                Keys.SHIFT	                    Shift key
                Keys.ALT	                    Alt key
                Keys.COMMAND	                Command key (Mac)

      - For Mac => Copy and Paste
              actions.sendKeys(Keys.COMMAND, "c").perform();
              actions.sendKeys(Keys.COMMAND, "v").perform();

      - Important Interview Points
            Question	                                                            Answer
            Which class handles keyboard and mouse actions?	                        Actions
            Which package contains Actions?	                                        org.openqa.selenium.interactions
            Which interface handles keyboard keys?	                                Keys is an enum
            Which method performs right-click?	                                    contextClick()
            Which method performs double-click?	                                    doubleClick()
            Which method performs mouse hover?	                                    moveToElement()
            Which method performs drag-and-drop?	                                dragAndDrop()
            Difference between build() and perform()?	                            build() creates a composite action; perform() executes it.

      - Interview one-liner: How to move mouse to Focus Element.
        moveToElement() in Selenium Actions class moves the mouse pointer over a specified WebElement and is commonly used to perform mouse hover operations.

 */

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Selenium_9_ActionsKeyboardandMouse
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        Actions actions = new Actions(driver);

        // 1. Left Click
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        WebElement addButton = driver.findElement( By.xpath("//button[text()='Add Element']"));
        actions.click(addButton).perform();

        // 2. Double Click
        driver.get("https://the-internet.herokuapp.com/");
        WebElement link = driver.findElement( By.linkText("Add/Remove Elements"));
        actions.doubleClick(link).perform();

        // 3. Right Click
        driver.get("https://the-internet.herokuapp.com/context_menu");
        WebElement box = driver.findElement(By.id("hot-spot"));
        actions.contextClick(box).perform();

        // Handle browser alert
        driver.switchTo().alert().accept();

        // 4. Mouse Hover
        driver.get("https://the-internet.herokuapp.com/hovers");
        WebElement image = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
        actions.moveToElement(image).perform();

        // 5. Drag and Drop
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        WebElement source = driver.findElement(By.id("column-a"));
        WebElement target = driver.findElement(By.id("column-b"));
        actions.dragAndDrop(source, target).perform();


        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement input = driver.findElement(By.tagName("input"));
        input.sendKeys("12345");
        Actions actns = new Actions(driver);

        // Select All and Copy
        Action action = actns.click(input)
                .sendKeys(Keys.COMMAND,"a")
                .sendKeys(Keys.COMMAND,"c")
                .sendKeys("54321")
                .sendKeys(Keys.COMMAND,"a")
                .sendKeys(Keys.COMMAND,"v")
                .doubleClick()
                .contextClick()
                .build();
        action.perform();

         /*
           // Other Way
                actions.keyDown(Keys.COMMAND)
                    .sendKeys("a")
                    .sendKeys("c")
                    .keyUp(Keys.COMMAND)
                    .build()
                    .perform();


                // Select All and Paste
                actions.click(input)
                        .keyDown(Keys.COMMAND)
                        .sendKeys("a")
                        .sendKeys("v")
                        .keyUp(Keys.COMMAND)
                        .build()
                        .perform();
        */


        driver.quit();
    }
}
