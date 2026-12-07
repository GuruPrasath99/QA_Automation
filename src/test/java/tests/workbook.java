package tests;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;

public class workbook {

    @Test
            public void wb() throws IOException {

        FileInputStream fis = new FileInputStream("C:\\Users\\Guru Prasath\\Downloads\\Test.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheetAt(0);

        int rowSize = sheet.getLastRowNum();

        int colSize = sheet.getRow(0).getLastCellNum();

        for(int i =1;i<=rowSize;i++)
        {

        Row row = sheet.getRow(i);

        for(int j=0;j<colSize;j++)
        {
            System.out.print(row.getCell(j)+"\t" + "|" +"\t");
        }
        System.out.println();
    }
        }

}
