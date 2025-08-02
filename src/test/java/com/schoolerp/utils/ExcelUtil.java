package com.schoolerp.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

public class ExcelUtil {

    @DataProvider(name = "stadata")
    public String[][] getdata(Method m) throws EncryptedDocumentException, IOException {
        String excelSheetName = m.getName();

        // File path
        File file = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\Excel.xlsx");

        // Read workbook
        FileInputStream fis = new FileInputStream(file);
        Workbook workbook = WorkbookFactory.create(fis);

        // Get sheet
        Sheet sheet = workbook.getSheet(excelSheetName);
        if (sheet == null) {
            System.out.println("Sheet with name '" + excelSheetName + "' not found.");
            System.out.println("Available sheets in the Excel file:");
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                System.out.println(" - " + workbook.getSheetName(i));
            }
            workbook.close();
            throw new RuntimeException("Sheet '" + excelSheetName + "' not found in Excel file.");
        }

        // Get total rows and columns
        int totalRows = sheet.getLastRowNum();
        Row rowCells = sheet.getRow(0);
        int totalCols = rowCells.getLastCellNum();

        // Read data
        String[][] testData = new String[totalRows][totalCols];
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");

        for (int i = 1; i <= totalRows; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < totalCols; j++) {
                Cell cell = row.getCell(j);
                if (cell == null) {
                    testData[i - 1][j] = "";
                    continue;
                }

                switch (cell.getCellType()) {
                    case STRING:
                        testData[i - 1][j] = cell.getStringCellValue();
                        break;
 
                       // below code i have written because in excel sheet data formate was not accepting with 08/09/2025  
                       
                    case NUMERIC:
                        if (DateUtil.isCellDateFormatted(cell)) {
                            testData[i - 1][j] = sdf.format(cell.getDateCellValue());
                        } else {
                            testData[i - 1][j] = String.valueOf((long) cell.getNumericCellValue());
                        }
                        break;

                    case BOOLEAN:
                        testData[i - 1][j] = String.valueOf(cell.getBooleanCellValue());
                        break;

                    case FORMULA:
                        testData[i - 1][j] = cell.getCellFormula();
                        break;

                    default:
                        testData[i - 1][j] = "";
                        break;
                }
            }
        }

        workbook.close();
        return testData;
    }
}
