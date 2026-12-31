package seleniumtopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/*
   - Web Tables in Selenium
   - A web table (<table>) consists of rows (<tr>) and cells (<td> for data, <th> for headers).
   - Selenium reads tables by finding rows and iterating over cells.

   - Common table locators:
        Locator                                   Purpose
        By.cssSelector("#id tbody tr")        All data rows
        By.cssSelector("#id thead th")        All header cells
        row.findElements(By.tagName("td"))    All cells in a row
        By.cssSelector("tr td:nth-child(n)")  Column n of all rows

   - XPath patterns:
        //table[@id='t1']//tr[2]/td[3]              Cell at row 2, column 3
        //tr[td[normalize-space()='Smith']]          Row where any cell = 'Smith'
        //tr[td[1][normalize-space()='Smith']]/td[3] Column 3 of Smith's row

   - Interview Questions:
        Q: How do you read all rows and columns from a web table?
        A: Use findElements(By.cssSelector("tbody tr")) for rows, then for each
           row call findElements(By.tagName("td")) for cells.

        Q: How do you get a specific cell value?
        A: Use XPath: //table[@id='t']//tr[2]/td[3] for row 2, column 3.

        Q: How do you count the total rows in a table?
        A: driver.findElements(By.cssSelector("#table1 tbody tr")).size()

        Q: How do you find a row that contains a specific value?
        A: Use XPath: //tr[td[normalize-space()='Smith']]

        Q: How do you verify table sorting?
        A: Read the column values into a List, sort a copy with Collections.sort(),
           then compare both lists.
 */
public class Selenium_16_WebTables {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/tables");

        // ── 1. Count rows and columns ──────────────────────────────
        List<WebElement> rows    = driver.findElements(By.cssSelector("#table1 tbody tr"));
        List<WebElement> headers = driver.findElements(By.cssSelector("#table1 thead th"));
        System.out.println("Total rows    : " + rows.size());
        System.out.println("Total columns : " + headers.size());

        // ── 2. Print all header names ──────────────────────────────
        System.out.println("\nTable Headers:");
        List<String> headerNames = new ArrayList<>();
        for (WebElement h : headers) {
            String text = h.getText().trim();
            headerNames.add(text);
            System.out.println("  " + text);
        }

        // ── 3. Print all table data ────────────────────────────────
        System.out.println("\nAll Table Data:");
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            for (WebElement cell : cells) {
                System.out.printf("%-20s", cell.getText());
            }
            System.out.println();
        }

        // ── 4. Read table into List<Map<header, value>> ───────────
        System.out.println("\nTable as List of Maps:");
        List<Map<String, String>> tableData = new ArrayList<>();
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            Map<String, String> rowMap = new LinkedHashMap<>();
            for (int i = 0; i < cells.size() && i < headerNames.size(); i++) {
                rowMap.put(headerNames.get(i), cells.get(i).getText().trim());
            }
            tableData.add(rowMap);
            System.out.println("  " + rowMap);
        }

        // ── 5. Find a specific row by cell value ──────────────────
        System.out.println("\nFind row where Last Name = 'Smith':");
        WebElement smithRow = driver.findElement(
            By.xpath("//table[@id='table1']//tr[td[normalize-space()='Smith']]")
        );
        System.out.println("  Row text : " + smithRow.getText());

        // ── 6. Get a specific cell by row and column ──────────────
        // Get email of person with Last Name = 'Smith'
        WebElement emailCell = driver.findElement(
            By.xpath("//table[@id='table1']//tr[td[1][normalize-space()='Smith']]/td[3]")
        );
        System.out.println("  Smith email: " + emailCell.getText());

        // ── 7. Get cell using row index and column index ──────────
        // Row 1, Column 2 (1-based index in CSS nth-child)
        String row1col2 = driver.findElement(
            By.cssSelector("#table1 tbody tr:nth-child(1) td:nth-child(2)")
        ).getText();
        System.out.println("\nRow 1, Col 2 value : " + row1col2);

        // ── 8. Sort by Last Name and verify ascending order ────────
        System.out.println("\nSort by Last Name (click header)...");
        driver.findElement(By.cssSelector("#table1 th:nth-child(1)")).click();

        List<String> actualOrder = new ArrayList<>();
        driver.findElements(By.cssSelector("#table1 tbody tr td:nth-child(1)"))
              .forEach(e -> actualOrder.add(e.getText().trim()));

        List<String> expectedOrder = new ArrayList<>(actualOrder);
        Collections.sort(expectedOrder);

        System.out.println("Actual order   : " + actualOrder);
        System.out.println("Expected order : " + expectedOrder);
        System.out.println("Is sorted asc  : " + actualOrder.equals(expectedOrder));

        driver.quit();
    }
}
