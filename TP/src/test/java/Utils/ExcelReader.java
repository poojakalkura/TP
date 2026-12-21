package Utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {

	   // private static final String EXCEL_PATH = "src/test/resources/InputSheet/TestData.xslx";

	    public static Map<String, String> getDataFromSheet(String sheetName, String testCaseId) 
	    {

	        Map<String, String> dataMap = new HashMap<>();
	        try (InputStream fis = Thread.currentThread().getContextClassLoader().getResourceAsStream("InputSheet/TestData.xlsx")) 
	        {
	            if (fis == null) 
	            {
	                throw new RuntimeException("❌ TestData.xlsx not found in resources");
	            }
	            Workbook workbook = WorkbookFactory.create(fis);
	            Sheet sheet = workbook.getSheet(sheetName);
	            if (sheet == null) 
	            {
	                throw new RuntimeException("❌ Sheet not found: " + sheetName);
	            }
	            Row headerRow = sheet.getRow(1);
	            
	            DataFormatter formatter = new DataFormatter();
	            for (int rowNum = 2; rowNum <= sheet.getLastRowNum(); rowNum++) 
	            {
	                Row dataRow = sheet.getRow(rowNum);
	                if (dataRow == null) {
	                    continue;
	                }
	                String currentTcId =formatter.formatCellValue(dataRow.getCell(0)).trim();
	                System.out.println("Id read from excel "+currentTcId);
	                if (testCaseId.equalsIgnoreCase(currentTcId)) 
	                {
	                    for (int col = 0; col < headerRow.getLastCellNum(); col++) 
	                    {
	                        String key = formatter.formatCellValue(headerRow.getCell(col)).trim();
	                        String value = formatter.formatCellValue(dataRow.getCell(col)).trim();
	                        dataMap.put(key, value);
	                    }
	                    break;
	                }
	            }
	            if (dataMap.isEmpty()) {
	                throw new RuntimeException(
	                    "Test Case ID not found: " + testCaseId);
	            }

	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }

	        return dataMap;
	    }
	    
	    public static List<Map<String, String>> getRowsFromSheet(String sheetName,int rowCount) 
	    {
	    	List<Map<String, String>> dataList = new ArrayList<>();
	        try (InputStream fis = Thread.currentThread().getContextClassLoader().getResourceAsStream("InputSheet/TestData.xlsx")) 
	        {
	        	if (fis == null) 
	        	{
	                throw new RuntimeException("❌ TestData.xlsx not found");
	            }
	            Workbook workbook = WorkbookFactory.create(fis);
	            Sheet sheet = workbook.getSheet(sheetName);
	            if (sheet == null) 
	            {
	                throw new RuntimeException("❌ Sheet not found: " + sheetName);
	            }
	            Row headerRow = sheet.getRow(0);
	            if (headerRow == null) 
	            {
	                throw new RuntimeException("❌ Header row missing");
	            }
	            int lastColumn = headerRow.getLastCellNum();
	            // Start from row 1 because row 0 is header
	            for (int rowNum = 1; rowNum <= rowCount;rowNum++) 
	            {
	                Row currentRow = sheet.getRow(rowNum);
	                if (currentRow == null) 
	                {
	                    break;
	                }
	                Map<String, String> rowData = new HashMap<>();
	                for (int col = 0; col < lastColumn; col++) 
	                {
	                    Cell headerCell = headerRow.getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
	                    Cell dataCell = currentRow.getCell(col,Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
	                    String key = headerCell.toString().trim();
	                    String value = dataCell.toString().trim();
	                    if (!key.isEmpty()) {
	                        rowData.put(key, value);
	                    }
	                }

	                dataList.add(rowData);
	            }

	            workbook.close();

	        } catch (Exception e) {
	            throw new RuntimeException("❌ Failed to read Excel rows", e);
	        }

	        return dataList;
	    }
}


	        