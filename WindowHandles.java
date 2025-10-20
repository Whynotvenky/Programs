package SeleniumConcepts.WindowHandles;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class WindowHandles {
    public WebDriver driver;

    @Test
    public void methods() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();


        //Naviagte secondwindow -- Normal Click
        // driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();

        //using explicit wait to click
        WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ele = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")));
        ele.click();

        String Parent = driver.getWindowHandle();
        // System.out.println(Parent);


        Set<String> Childwindows = driver.getWindowHandles();
        //System.out.println(windowIds);


        for (String win : Childwindows) {
            String title = driver.switchTo().window(win).getTitle();

            //if(title.equals("OrangeHRM"))
            if (title.equals("Human Resources Management Software | HRMS | OrangeHRM")) {

                System.out.println(driver.getCurrentUrl());
                //some validation on the parent window
                driver.findElement(By.xpath("//button[text()='Contact Sales']")).click();

            }
        }
        driver.switchTo().window(Parent);

        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");

        driver.findElement((By.xpath("//button[normalize-space()='Login']"))).click();

        System.out.println(driver.getCurrentUrl());



        /*
        //Parentwindow
        https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index
//Childwindow
        https://www.orangehrm.com/
        */


        //Appoach2
		/*List<String> windowList=new ArrayList(windowIDs);

		String parentID=windowList.get(0);
		String childID=windowList.get(1);

		//switch to child window
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());

		//switch to parent window
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		*/
    }

}
