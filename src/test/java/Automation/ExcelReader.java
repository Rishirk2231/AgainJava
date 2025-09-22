package Automation;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;


public class ExcelReader {
	
	//String excelsheetname = "LoginDatas";   --> Instead of use sheet name we use string name
	
	
	//File --> Workbook --> Sheets --> cells, rows and columns
	
	
	@DataProvider //supply the data from excel to the test case
	public String[][] getData() throws IOException {
	
	File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\Exceldatas\\Testdatass.xlsx");
	
	//Step 1: File
	
	FileInputStream fis = new FileInputStream(f);
	
	//Step 2 : Workbook
	
	Workbook wb = WorkbookFactory.create(fis);
	
	//Step 3 : sheet
	
	Sheet sheetname = wb.getSheet("LoginDatas");  // or else we can give it in string name in up its commented
	
	//Step 4 : To find rows and columns
	
	int rows = sheetname.getPhysicalNumberOfRows();
	System.out.println(rows);
	
	int columns = sheetname.getRow(0).getPhysicalNumberOfCells();
	System.out.println(columns);
	
	//Step 5 : Data formatter
	
	DataFormatter format = new DataFormatter();
	String[][] testdata = new String[rows-1][columns];	
	
	for(int row=1; row<rows; row++) {  // no title so starts with 1
		
		
		for(int col =0; col<columns; col++) {
			
		testdata[row-1][col] = format.formatCellValue(sheetname.getRow(row).getCell(col));

		System.out.println(testdata[row-1][col]);
		}
	}
	
	return testdata;
	
	
	}

}
