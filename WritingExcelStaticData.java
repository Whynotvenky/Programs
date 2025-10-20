package SeleniumConcepts.Excel;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileOutputStream;
import java.io.IOException;

public class WritingExcelStaticData {
//Excel File --> workbook --> sheets --> Rows -- cells

    @Test
    public static void main(String[] args) throws IOException {
        //File --> System.getProperty("user.dir") --> represent the current project

        //FileOutputStream file=new FileOutputStream("(System.getProperty("user.dir")+"/TestData//myfile.xlsx"));

        FileOutputStream file = new FileOutputStream("/Users/venkateshk/Documents/GitHub/JavaPrograms/TestData/myfile.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(); //Create Excel sheet
        XSSFSheet sheet = workbook.createSheet("Data"); //Create sheet

        XSSFRow row1 = sheet.createRow(0); //Create Row
        row1.createCell(0).setCellValue("wecome"); // create cell and set value
        row1.createCell(1).setCellValue(123);
        row1.createCell(2).setCellValue(5453);

        XSSFRow row2 = sheet.createRow(0); //Create Row
        row2.createCell(0).setCellValue("Java"); // create cell and set value
        row2.createCell(1).setCellValue(3);
        row2.createCell(2).setCellValue("Automation");

        XSSFRow row3 = sheet.createRow(0); //Create Row
        row3.createCell(0).setCellValue("Auto"); // create cell and set value
        row3.createCell(1).setCellValue(4);
        row3.createCell(2).setCellValue("Java");


        workbook.write(file);
        workbook.close();
        file.close();

        System.out.println("File is  created");


    }
}
