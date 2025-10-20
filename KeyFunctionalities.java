package SeleniumConcepts.KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


/*
Keyboard‑based Dropdown Interaction
Sometimes using click() isn’t enough, or the UI requires using the keyboard (arrow keys, enter, etc.).
This is especially common with autocomplete fields or when you can type then select.

Keyboard‑based Dropdown Interaction

Sometimes using click() isn’t enough, or the UI requires using the keyboard (arrow keys, enter, etc.). This is especially common with autocomplete fields or when you can type then select.

How to Use Keyboard Actions

Selenium provides methods like sendKeys(...) and the Actions class.
Selenium provides methods like sendKeys(...) and the Actions class.

 */
public class KeyFunctionalities {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();


// Suppose there is an input box or a visible part of the dropdown
        WebElement input = driver.findElement(By.id("autocompleteInput"));
        input.click(); // focus

// send typing
        input.sendKeys("Part of name");

// wait for suggestions to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@id='suggestions']/li")));

// then you can navigate using arrow keys
        input.sendKeys(Keys.ARROW_DOWN);
        input.sendKeys(Keys.ARROW_DOWN);
        input.sendKeys(Keys.ENTER);


        //Or using Actions for more complex flows:

        /*
        Actions actions = new Actions(driver);
actions.moveToElement(input)
       .click()
       .sendKeys("Some text")
       .pause(Duration.ofMillis(500))
       .sendKeys(Keys.DOWN)
       .sendKeys(Keys.ENTER)
       .build()
       .perform();

         */


    }
}
