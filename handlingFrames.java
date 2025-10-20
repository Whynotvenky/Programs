package SeleniumConcepts.AlertsandFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class handlingFrames {

    @Test
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://ui.vision/demo/webtest/frames/");
        driver.manage().window().maximize();

        WebElement Frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        driver.switchTo().frame(Frame1);

        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
        driver.switchTo().defaultContent();

        WebElement Frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
        driver.switchTo().frame(Frame2);
        driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Automation");
        Thread.sleep(5000);
        driver.switchTo().defaultContent();


        WebElement Frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
        driver.switchTo().frame(Frame3);
        driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("programming");

        //swith to inner frame (part of frame3)
        driver.switchTo().frame(0);  // switched to inner frame
        driver.findElement(By.xpath("//div[@class='AB7Lab Id5V1']")).click();
        Thread.sleep(5000);
        driver.switchTo().defaultContent();

        WebElement Frame4 = driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
        driver.switchTo().frame(Frame4);
        driver.findElement(By.xpath("//input[@name='mytext4']")).sendKeys("programming");

        driver.quit();

    }
}
