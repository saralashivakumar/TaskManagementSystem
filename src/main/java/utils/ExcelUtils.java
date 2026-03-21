package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    static XSSFWorkbook workbook;
    static XSSFSheet sheet;

    public static void setExcelFile(String path, String sheetName) throws IOException {

        FileInputStream fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);

        if (sheet == null) {
            throw new RuntimeException("Sheet not found: " + sheetName);
        }

        System.out.println("Excel loaded successfully ✅");
    }

    // ✅ FIXED METHOD
    public static String getCellData(int row, int col) {

        DataFormatter formatter = new DataFormatter();
        Row rowData = sheet.getRow(row);

        if (rowData == null) return "";

        Cell cell = rowData.getCell(col);

        if (cell == null) return "";

        return formatter.formatCellValue(cell);
    }

    public static int getRowCount() {
        return sheet.getLastRowNum();
    }
}