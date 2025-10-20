package SeleniumConcepts.Screenshots;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class SSL
{
    @Test
    public static void main(String[] args) throws InterruptedException
    {
        ChromeOptions options=new ChromeOptions();

        options.setAcceptInsecureCerts(true);

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://expired.badssl.com/");

        System.out.println("title of the page:"+driver.getTitle()); //Privacy error



    }

}
