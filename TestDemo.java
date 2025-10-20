package SeleniumConcepts;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.EvaluationWorkbook;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.awt.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

public class TestDemo {
    @Test
    public static void main(String[] args) throws IOException, InterruptedException {


        /*
        //***************Brooken links*******************
        WebDriver driver=new ChromeDriver();
        driver.get("http://www.deadlinkcity.com/");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

        List <WebElement> allkinks=driver.findElements(By.tagName("a"));
        System.out.println(allkinks.size());

       //take the attribute

        int numofBrokenlinks=0;

        for(WebElement links:allkinks)
        {
          String hrf=links.getAttribute("href");

          if(hrf==null || hrf.isEmpty())
          {
              System.out.println("The hrfvalue null or empty: not possible to check");
              continue;
          }

          try
          {
            //hit url to the server
            URL linkurl=new URL(hrf); // converted href value from string to URL format

           HttpURLConnection conn=(HttpURLConnection) linkurl.openConnection(); // open connection to the server
            conn.connect(); //connect to server and sent request  the server

            if(conn.getResponseCode()>=400) {
                System.out.println(hrf + "=====>Broken links");
                numofBrokenlinks++;
            }
            else
                {
                    System.out.println(hrf + "=====>Not a Broken links");

                }
            }
          catch (Exception e)
          {

          }

            System.out.println("Number of broken links:"+ numofBrokenlinks); //42
    }
*/


        //************ Handlin Alerts *************///
/*
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

        /*
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click(); // opens alert box
		Thread.sleep(5000);

		Alert myal=driver.switchTo().alert();
        myal.accept(); //alert with OK button
        myal.dismiss(); //alert with CANCEL button
        myal.sendKeys("hello");
*/

        //********** Prompt alert- Input box **********
/*
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click(); //opens alert
        Thread.sleep(5000);


        Alert myalert=driver.switchTo().alert();


        System.out.println("Text msg on alert:"+myalert.getText()); //I am a JS prompt

        myalert.sendKeys("John");
        myalert.accept();

        String res=driver.findElement(By.xpath("//p[@id='result']")).getText();

        if(res.contains("John"))
        {
            System.out.println("test passed");
        }
        else
        {
            System.out.println("test failed");
        }

*/
        //********* HandleAlertusingExplicitwait *********
        /*
        WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));

       Alert al= mywait.until(ExpectedConditions.alertIsPresent());
       al.accept();
        */


        //************* handlingFrames ************
/*
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

        WebElement Frame1=  driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        driver.switchTo().frame(Frame1);

        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
        driver.switchTo().defaultContent();

        WebElement Frame2=  driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
        driver.switchTo().frame(Frame2);
        driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Automation");
        Thread.sleep(5000);
        driver.switchTo().defaultContent();



        WebElement Frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
        driver.switchTo().frame(Frame3);
        driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("programming");

        //swith to inner frame (part of frame3)
        driver.switchTo().frame(0);  // switched to inner frame
        driver.findElement(By.xpath("//div[@class='AB7Lab Id5V1']")).click();
        Thread.sleep(5000);
        driver.switchTo().defaultContent();

        WebElement Frame4=  driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
        driver.switchTo().frame(Frame4);
        driver.findElement(By.xpath("//input[@name='mytext4']")).sendKeys("programming");

        driver.quit();

*/


        //********** CheckBoxes **********
/*
        WebDriver driver=new ChromeDriver();
        driver  =new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
*/
        // driver.findElement(By.xpath("//input[@id='sunday']")).click();

        //3) selecting all the checkboxes
        // List <WebElement> allchk=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        // List<WebElement> allchk=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

/*
       System.out.println(allchk.size());

       for(int i=0;i<=allchk.size();i++)
       {
           allchk.get(i).click();
       }

*/
        /*
        for(WebElement all:allchk)
        {
            all.click();
        }

*/
        //4) select last 3 checkboxes
        //total number of check boxes - how many check boxes do you want to select = starting index
/*
        for(int i=4;i<=allchk.size();i++)
        {
            allchk.get(i).click();
        }
*/

        //5) select first 3 checkboxes
         /*
        for(int i=0;i<3;i++)
        {
            checkboxes.get(i).click();

        }
        */

        //8) select checkbox based on the value -- using switch case

        /*
        String weekname="monday" ;

        switch (weekname)
        {
            case "monday" : driver.findElement(By.xpath("//input[@id='sunday']")).click();
            break;

            case "tuesday" : driver.findElement(By.xpath("//input[@id='tuesady']")).click();
            break;

            case "wednesday" : driver.findElement(By.xpath("//input[@id='wednesday']")).click();
            break;

            case "thursday" : driver.findElement(By.xpath("//input[@id='thursday']")).click();
            break;

            case "friday" : driver.findElement(By.xpath("//input[@id='thrusday']")).click();
            break;

            case "saturday" : driver.findElement(By.xpath("//input[@id='saturday']")).click();
            break;

            default: System.out.println("Invalid week");

        }

*/


        //********** Radio Buttons **********

        /*
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

WebElement male=driver.findElement(By.id("male"));

System.out.println("before selection ");
System.out.println("select status of the male radio butto:" +male.isSelected());
        male.click();

        System.out.println("After selection ");
        System.out.println("select status of the male radio butto:" +male.isSelected());


*/

        /*
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

      WebElement drp= driver.findElement(By.xpath("//select[@id='country']"));

        Select sc=new Select(drp);
        */

        //sc.selectByIndex(1);
        // sc.selectByValue("canada");
        // sc.selectByVisibleText("France");


        //capture the options from the dropdown
/*
       List <WebElement> optn=sc.getOptions();
        System.out.println(optn.size());

        //printing the options

        for(int i=0;i<=optn.size();i++)
        {
           System.out.println(optn.get(i).getText());
        }
*/

        /*
        for(WebElement op:optn)
        {
            System.out.println(op.getText());
        }

*/


//********* HandleHiddenDropDown ********

        //******** GoogleSearch_AutoSuggestDropDown ********
        /*
        WebDriver driver=new ChromeDriver();

        driver.manage().deleteAllCookies(); //deletes all the cookies in your browser

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("http://www.google.com");

        driver.manage().window().maximize();

        driver.findElement(By.name("q")).sendKeys("selenium");//Search box

        List <WebElement> all= driver.findElements(By.xpath("//div[@class='pcTkSc']"));
      System.out.println(all.size());

      for(int i=0;i<=all.size();i++)
      {
         System.out.println( all.get(i).getText());
         if(all.get(i).getText().equals("selenium"))
         {
             all.get(i).click();
             break;
         }
      }


*/

// ********* BoostrapDropDown   **********
/*
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click(); // opens dropdown options


        //1) Select single option
        //driver.findElement(By.xpath("//input[@value='Java']")).click();

        //2) capture all the options and find out size
        List<WebElement> options = driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));
        System.out.println("Number of options:" + options.size()); //14

        //3) printing options from dropdown
		/*for(WebElement op:options)
		{
			System.out.println(op.getText());
		}
		*/

        /*
        //4) select multiple options
        for (WebElement op : options) {
            String option = op.getText();

            if (option.equals("Java") || option.equals("Python") || option.equals("MySQL")) {
                op.click();
            }
        }

       */

        // ******** AuthenticatedPopup  *********

        /*
        WebDriver driver=new ChromeDriver();

        //driver.get("http://the-internet.herokuapp.com/basic_auth"); //URL

        //syntax
        //http://username:password@the-internet.herokuapp.com/basic_auth   //Added Username and Pswrd

        driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");

        driver.manage().window().maximize();
*/


        //***********  MouseOver ************
/*
        WebDriver driver=new ChromeDriver();

        driver.get("https://demo.opencart.com/");
        driver.manage().window().maximize();

        WebElement desktops=driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
        WebElement mac=driver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
        Actions act=new Actions(driver);

        act.moveToElement(desktops).moveToElement(mac).build().perform();
        */

        //RightClickAction
        /*
        WebDriver driver=new ChromeDriver();

        driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        driver.manage().window().maximize();

        WebElement button=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));


        Actions act=new Actions(driver);

        act.contextClick(button).build().perform();

        //click on copy
        driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();

        Thread.sleep(5000);

        //close alert box
        driver.switchTo().alert().accept();

        */


        //DoubleClick
        /*
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
        driver.manage().window().maximize();

        //switch to frame
        driver.switchTo().frame("iframeResult");

        WebElement box1=driver.findElement(By.xpath("//input[@id='field1']"));
        WebElement box2=driver.findElement(By.xpath("//input[@id='field2']"));
        WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));

        box1.clear(); // clears box1
        box1.sendKeys("WELCOME");

        //Double click action on the button
        Actions act=new Actions(driver);
        act.doubleClick(button).perform();

        //validation : box2 should contains "WELCOME"
        String text=box2.getAttribute("value");

        if(text.equals("WELCOME"))
        {
            System.out.println("Text copied..");
        }
        else
        {
            System.out.println("Text Not copied properly..");
        }
*/

        //Drag and Drop
        /*
        WebDriver driver = new ChromeDriver();

        driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
        //driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();


        Actions act = new Actions(driver);
        //drag and drop1
        WebElement source=driver.findElement(By.xpath("//div[@id='box6']"));
        WebElement target=driver.findElement(By.xpath("//div[@id='box106']"));

        act.dragAndDrop(source,target).build().perform();

*/
        //ActionsVSAction
        /*
         WebDriver driver = new ChromeDriver();

        driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        driver.manage().window().maximize();

        WebElement button=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));

        Actions act=new Actions(driver);

        Action myaction=act.contextClick(button).build(); // building/creating an action and storing into a variable

        myaction.perform();  // we are performing/completing action

         */

        //***********  Excel *****************

        //READING FROM EXCEL
        /*
         //File --> System.getProperty("user.dir") --> represent the current project
        // FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"/TestData/data.xlsx");

        FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"/TestData/data.xlsx");

        //Workbook
        XSSFWorkbook workbook=new XSSFWorkbook(file);

        //Sheet
       XSSFSheet sheet= workbook.getSheet("Sheet1");

       //Row
       int totalrows= sheet.getLastRowNum();


       //Cell
       int totalcell= sheet.getRow(1).getLastCellNum();

        System.out.println(totalrows); //row count start from Zero
        System.out.println(totalcell); //cell count start from One  according to Java (zero starts)


        //increment Rows --- Outer Loop for Row
 for(int r=0;r<=totalrows;r++)
 {
     XSSFRow currentcell =sheet.getRow(r);

     for(int c=0;c<totalcell;c++)
     {
        XSSFCell cell= currentcell.getCell(c);
       System.out.println(cell.toString()+"\t");  // here used for +"\t" to show table format

     }
     System.out.println();

 }
workbook.close();
 file.close();

*/

        //Writting Excel Data

        /*
        //File --> System.getProperty("user.dir") --> represent the current project

        //FileOutputStream file=new FileOutputStream("(System.getProperty("user.dir")+"/TestData//myfile.xlsx"));

        FileOutputStream file=new FileOutputStream("/Users/venkateshk/Documents/GitHub/JavaPrograms/TestData/myfile.xlsx");

        XSSFWorkbook workbook=new XSSFWorkbook(); //Create Excel sheet
        XSSFSheet sheet =workbook.createSheet("sheetname"); //Create sheet

        XSSFRow row1=sheet.createRow(0);//Create Row
        row1.createCell(1).setCellValue("venku");
        row1.createCell(2).setCellValue("danu");
        row1.createCell(3).setCellValue("manu");
        row1.createCell(4).setCellValue("shiva");


        XSSFRow row2=sheet.createRow(0);//Create Row

        row2.createCell(5).setCellValue("danu");
        row2.createCell(6).setCellValue("manu");
        row2.createCell(8).setCellValue("shiva");

        workbook.write(file);
        workbook.close();
        file.close();

        System.out.println("File is  created");

*/

        //Write Data into specific row and cell
        /*

         FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfileRandom.xlsx");

        XSSFWorkbook workbook=new XSSFWorkbook();

        XSSFSheet sheet=workbook.createSheet("Data");

        XSSFRow row=sheet.createRow(3);
        XSSFCell cell=row.createCell(4);

        cell.setCellValue("WELCOME");



        workbook.write(file);
        workbook.close();
        file.close();

        System.out.println("File is creataed.....");

         */

        //Writing Dynamic Data

        /*
         FileOutputStream file=new FileOutputStream("/Users/venkateshk/Documents/GitHub/JavaPrograms/TestData/Dynamicfile.xlsx");

        XSSFWorkbook workbook=new XSSFWorkbook(); //Create Excel sheet
        XSSFSheet sheet =workbook.createSheet("Data"); //Create sheet

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter How many rows?");
        int noofrows= sc.nextInt();

        System.out.println("Enter How many Cells?");
        int noofcells =sc.nextInt();

        //Creating row Outer loop
        for(int r=0;r<=noofrows;r++)
        {

           XSSFRow currentrow= sheet.createRow(r);

            for(int c=0;r<noofcells;c++) //Creating cell inner loop
            {
               XSSFCell cell= currentrow.createCell(c);
               cell.setCellValue(sc.next()); //next -- is represnts enter anything
            }
        }
        workbook.write(file); //attach the work book
        workbook.close();
        file.close();

        System.out.println("File is created");
         */

        //*********** Window Handles *************


        //*********** WebTable *************


    }
}
