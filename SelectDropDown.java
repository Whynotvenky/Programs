package SeleniumConcepts.DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class SelectDropDown {
    @Test
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        WebElement drpCountryEle = driver.findElement(By.xpath("//select[@id='country']"));

        Select sc = new Select(drpCountryEle);

        //select option from the drop down

        //drpCountry.selectByVisibleText("France");
        //drpCountry.selectByValue("japan");
        //drpCountry.selectByIndex(2);

        //capture the options from the dropdown

        List<WebElement> all = sc.getOptions();
     /*
       System.out.println( all.size());

        //printing the options
        for(int i=0;i<all.size();i++)
       {
           System.out.println(all.get(i).getText());


       }
*/

        //enhanced for loop
        for (WebElement drop : all) {
            System.out.println(drop.getText());
        }


    }
}
