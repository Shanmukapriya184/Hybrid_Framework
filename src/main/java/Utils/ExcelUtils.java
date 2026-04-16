package Utils;


import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.*;

public class ExcelUtils {

    public static Object[][] getData(String filePath, String sheetName) throws Exception {

        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rows - 1][1];

        // 👉 Loop rows (skip header)
        for (int i = 1; i < rows; i++) {

            Map<String, String> map = new HashMap<>();

            // 👉 Loop columns
            for (int j = 0; j < cols; j++) {

                String header = sheet.getRow(0).getCell(j).toString();
                String value = sheet.getRow(i).getCell(j).toString();

                map.put(header, value);
            }

            data[i - 1][0] = map;
        }

        wb.close();
        fis.close();

        return data;
    }
}