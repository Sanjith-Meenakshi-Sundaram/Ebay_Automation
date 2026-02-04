package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static String[][] readData() {

        String fileName = "src\\test\\resources\\testdata\\saucedemonames.xlsx";
        XSSFWorkbook workbook = null;

        try {
            FileInputStream fis = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(fis);

        } catch (Exception e) {
            System.out.println("Excel file not found: " + e.getMessage());
            return null;
        }

        //Use correct sheet name
        XSSFSheet sheet = workbook.getSheetAt(0); // first sheet automatically
        
        if (sheet == null) {
            System.out.println("Sheet not found!");
            return null;
        }

        // Row and Column count
        int rowCount = sheet.getLastRowNum(); // excluding header
        int colCount = sheet.getRow(0).getLastCellNum();

        System.out.println("Total Rows: " + rowCount);
        System.out.println("Total Cols: " + colCount);

        // Dynamic array
        String[][] data = new String[rowCount][colCount];

        DataFormatter df = new DataFormatter();

        for (int row = 1; row <= rowCount; row++) {  // start from row 1 (skip header)
            for (int col = 0; col < colCount; col++) {
                data[row - 1][col] = df.formatCellValue(sheet.getRow(row).getCell(col));
                System.out.print(data[row - 1][col] + "\t");
            }
            System.out.println();
        }

        return data;
    }
}
