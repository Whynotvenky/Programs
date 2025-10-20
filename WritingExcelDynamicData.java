package SeleniumConcepts.Excel;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class WritingExcelDynamicData {

    @Test
    public static void main(String[] args) throws IOException {

        //File --> System.getProperty("user.dir") --> represent the current project

        //FileOutputStream file=new FileOutputStream("(System.getProperty("user.dir")+"/TestData//myfile.xlsx"));

        FileOutputStream file = new FileOutputStream("/Users/venkateshk/Documents/GitHub/JavaPrograms/TestData/Dynamicfile.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(); //Create Excel sheet
        XSSFSheet sheet = workbook.createSheet("Data"); //Create sheet

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter How many rows?");
        int noofrows = sc.nextInt();

        System.out.println("Enter How many Cells?");
        int noofcells = sc.nextInt();

        //Creating row Outer loop
        for (int r = 0; r <= noofrows; r++) {

            XSSFRow currentrow = sheet.createRow(r);

            for (int c = 0; r < noofcells; c++) //Creating cell inner loop
            {
                XSSFCell cell = currentrow.createCell(c);
                cell.setCellValue(sc.next()); //next -- is represnts enter anything
            }
        }
        workbook.write(file); //attach the work book
        workbook.close();
        file.close();

        System.out.println("File is created");


    }
}
