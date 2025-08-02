package TestNG;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.*;

import java.io.IOException;

public class Exceltest {

    public static void main(String[] args) throws IOException {
        String location = "./Testexcel/Exceldemo.xlsx";
        XSSFWorkbook wb = new XSSFWorkbook(location);
        XSSFSheet Sheet = wb.getSheetAt(0);
        for (int i = 1; i <= 2; i++) {
            XSSFRow row = Sheet.getRow(i);
            for (int j = 0; j <=2; j++) {
                XSSFCell cell = row.getCell(j);
                

                String value = cell.getStringCellValue();
                System.out.println(value);

            }
        }
    }
}