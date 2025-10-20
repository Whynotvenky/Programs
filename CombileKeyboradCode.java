package SeleniumConcepts.KeyboardActions;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CombileKeyboradCode {

    public class DropdownHandler {

        public static void main(String[] args) {
            System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
            WebDriver driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            try {
                driver.get("https://example.com/pageWithDropdowns");

                // 1. Standard select
                WebElement selectElem = driver.findElement(By.id("standardSelect"));
                Select dropdown = new Select(selectElem);
                dropdown.selectByVisibleText("Option 2");
                // Or by value
                // dropdown.selectByValue("optVal2");

                // 2. Hidden/custom dropdown
                selectHiddenDropdownOption(driver,
                        "//div[@class='dropdown-trigger']",        // visible trigger
                        "//ul[@class='dropdown-menu']/li",        // options list
                        "Desired Option Text"
                );

                // 3. Keyboard/autocomplete style
                WebElement autoInput = driver.findElement(By.id("autocompleteInput"));
                autoInput.click();
                autoInput.sendKeys("Part");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']/li")));
                autoInput.sendKeys(Keys.DOWN);
                autoInput.sendKeys(Keys.ENTER);

            } finally {
                driver.quit();
            }
        }

        public static void selectHiddenDropdownOption(WebDriver driver, String triggerXpath,
                                                      String optionsXpath, String optionText) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement trigger = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(triggerXpath)));
            trigger.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(optionsXpath)));
            List<WebElement> options = driver.findElements(By.xpath(optionsXpath));
            for (WebElement opt : options) {
                if (opt.getText().trim().equals(optionText)) {
                    opt.click();
                    return;
                }
            }
            throw new NoSuchElementException("Option '" + optionText + "' not found");
        }

    }

}
