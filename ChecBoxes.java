package SeleniumConcepts.CheckBoxRadioButton;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class ChecBoxes {

    @Test
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //WebElement sun=driver.findElement(By.xpath("//input[@id='sunday']"));
        //sun.click();

        //3) selecting all the checkboxes
        /*
        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));

        for(int i=0;i<=checkboxes.size();i++)
        {
            checkboxes.get(i).click();
        }
*/
        /*
        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));

        for(WebElement check:checkboxes)
        {
            check.click();
        }
*/
        //4) select last 3 checkboxes
        //total number of check boxes - how many check boxes do you want to select = starting index

        /*
        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));

        for(int i=4;i<=checkboxes.size();i++)
        {
            checkboxes.get(i).click();
        }
        */

        //5) select first 3 checkboxes
        /*
        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));

        for(int i=0;i<3;i++)
        {
            checkboxes.get(i).click();

        }
        */


        //8) select checkbox based on the value -- using switch case

        String weekname = "Saturday";

        switch (weekname) {
            case "Sunday":
                driver.findElement(By.xpath("//input[@id='sunday']")).click();
                break;

            case "Monday":
                driver.findElement(By.xpath("//input[@id='monday']")).click();
                break;

            case "Tuesday":
                driver.findElement(By.xpath("//input[@id='tuesday']")).click();
                break;

            case "Wednessday":
                driver.findElement(By.xpath("//input[@id='wednessday']")).click();
                break;

            case "Thursday":
                driver.findElement(By.xpath("//input[@id='thursday']")).click();
                break;

            case "Friday":
                driver.findElement(By.xpath("//input[@id='friday']")).click();
                break;

            case "Saturday":
                driver.findElement(By.xpath("//input[@id='saturday']")).click();
                break;
            default:
                System.out.println("Invalid week name");
        }

    }
}
