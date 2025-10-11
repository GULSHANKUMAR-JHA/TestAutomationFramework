package com.schoolerp.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.*;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

public class ExcelUtil {

    /**
     * This DataProvider returns data in String[][] form.
     * Suitable for simple TestNG tests.
     */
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

    /**
     * Grouped Excel Reader: returns list of maps where each map is a row with column header as key.
     * Suitable for grouped tests where multiple rows of data are needed together.
     */
    public static List<Map<String, String>> getData(String excelFilePath, String sheetName) throws IOException {
        List<Map<String, String>> data = new ArrayList<>();
        FileInputStream fis = new FileInputStream(new File(excelFilePath));
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            workbook.close();
            throw new RuntimeException("Sheet '" + sheetName + "' not found in Excel file.");
        }

        Row headerRow = sheet.getRow(0);
        int totalCols = headerRow.getLastCellNum();
        int totalRows = sheet.getLastRowNum();

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");

        for (int i = 1; i <= totalRows; i++) {
            Row row = sheet.getRow(i);
            Map<String, String> rowData = new LinkedHashMap<>();
            for (int j = 0; j < totalCols; j++) {
                String key = headerRow.getCell(j).getStringCellValue();
                Cell cell = row.getCell(j);
                String value = "";
                if (cell != null) {
                    switch (cell.getCellType()) {
                        case STRING:
                            value = cell.getStringCellValue();
                            break;
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                value = sdf.format(cell.getDateCellValue());
                            } else {
                                value = String.valueOf((long) cell.getNumericCellValue());
                            }
                            break;
                        case BOOLEAN:
                            value = String.valueOf(cell.getBooleanCellValue());
                            break;
                        case FORMULA:
                            value = cell.getCellFormula();
                            break;
                        default:
                            value = "";
                    }
                }
                rowData.put(key, value);
            }
            data.add(rowData);
        }
        workbook.close();
        return data;
    }
}
