package SeleniumConcepts.Screenshots;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class HeadlessTesting
{

    @Test
    public static void main(String[] args)
    {
        ChromeOptions options=new ChromeOptions();
        options.addArguments("--headless=new");

        WebDriver driver=new ChromeDriver(options);

        driver.get("https://demo.opencart.com/");

       String act_title= driver.getTitle();

        if(act_title.equals("Your Store"))
        {
            System.out.println("Test Passed");
        }
        else
        {
            System.out.println("Test Failed");
        }

        driver.quit();


    }
}
