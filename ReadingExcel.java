package SeleniumConcepts.Excel;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

//Excel File --> workbook --> sheets --> Rows -- cells
public class ReadingExcel {

    @Test
    public static void main(String[] args) throws IOException {

        //File --> System.getProperty("user.dir") --> represent the current project
        // FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"/TestData/data.xlsx");

        FileInputStream file = new FileInputStream("/Users/venkateshk/Documents/GitHub/JavaPrograms/TestData/data.xlsx");

        //Workbook
        XSSFWorkbook workbook = new XSSFWorkbook(file);

        //Sheet
        XSSFSheet sheet = workbook.getSheet("sheet1");  //XSSFSheet sheet= workbook.getSheetAt(0);    //not preferable

        //Row
        int totalrows = sheet.getLastRowNum(); // it will return last row num

        //Cell
        int totalcells = sheet.getRow(1).getLastCellNum(); //it will return last cell num from extract this row

        System.out.println(totalrows); //row count start from Zero
        System.out.println(totalcells); //cell count start from One  according to Java (zero starts)

        //increment Rows --- Outer Loop for Row
        for (int r = 0; r <= totalrows; r++) {
            XSSFRow currentrow = sheet.getRow(r);

            for (int c = 0; c < totalcells; c++) // Inner Loop for Cell
            {
                XSSFCell cell = currentrow.getCell(c);
                System.out.println(cell.toString() + "\t"); // here used for +"\t" to show table format

            }
            System.out.println();

        }
        workbook.close();
        file.close();
    }

}
