package SeleniumConcepts.JavaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FileUpload {
    @Test
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
        driver.manage().window().maximize();

        //single file upload
        /*
        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("/Users/venkateshk/Documents/AUTOAMTION/2.Selenium-Day 21 to Day 62/Day37 - JavaScriptExecutor");

        if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Day37 - JavaScriptExecutor"))
        {
            System.out.println("Successfull");
        }
        else
        {
            System.out.println("Not Successfull");
        }
*/

        //Multiple files uploaded
        String file1 = "/Users/venkateshk/Documents/AUTOAMTION/2.Selenium-Day 21 to Day 62/Day37 - JavaScriptExecutor";
        String file2 = "/Users/venkateshk/Documents/AUTOAMTION/2.Selenium-Day 21 to Day 62/Day37 - JavaScriptExecutor";

        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1 + "\n" + file2);

        int noOfFilesUploaded = driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();

        //validation 1 - Number of files
        /*
        if(noOfFilesUploaded==2)
        {
            System.out.println("All Files are uploaded");
        }
        else
        {
            System.out.println("Files are not uploaded or incorrect files uploaded");
        }

*/

        //validate file names

        if (driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Test1.txt")
                && driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Test2.txt")) {
            System.out.println("File names matching..");
        } else {
            System.out.println("Files are not not matching.");
        }

    }
}
