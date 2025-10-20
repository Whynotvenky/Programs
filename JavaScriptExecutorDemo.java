package SeleniumConcepts.JavaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.internal.invokers.Arguments;

public class JavaScriptExecutorDemo {

    @Test
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;    //JavascriptExecutor js=driver;

        //driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Hello");

        // passing the text into inputbox - alternate of sendKeys()
        /*
        WebElement input=driver.findElement(By.xpath("//input[@id='name']"));
        js.executeScript("arguments[0].setAttribute('value','John')",input);
*/

        // clicking on element - alternate of click()
        WebElement sundaybtn = driver.findElement(By.xpath("//input[@id='sunday']"));
        js.executeScript("arguments[0].click()", sundaybtn);

        driver.close();


    }
}
