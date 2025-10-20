package SeleniumConcepts.MouseOver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
        //driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();


        Actions act = new Actions(driver);
        //drag and drop1
        WebElement source = driver.findElement(By.xpath("//div[@id='box6']"));
        WebElement target = driver.findElement(By.xpath("//div[@id='box106']"));

        act.dragAndDrop(source, target).build().perform();

        //drag and drop2
        WebElement washington = driver.findElement(By.xpath("//div[@id='box3']"));
        WebElement us = driver.findElement(By.xpath("//div[@id='box103']"));

        act.dragAndDrop(washington, us).perform();

    }
}
