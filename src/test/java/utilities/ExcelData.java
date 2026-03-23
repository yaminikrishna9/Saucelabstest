package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.testng.annotations.DataProvider;

public class ExcelData {
	@DataProvider(name="xceldata")
	public static Object[][] dataExcel() throws IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Aparna\\com.project1.artifact1\\src\\test\\resources\\data.xlsx");
		Workbook wb=new XSSFWorkbook(fis);
		
		Sheet sh=wb.getSheetAt(0);
		
		int rowcount=sh.getPhysicalNumberOfRows();
		System.out.println(rowcount);
		
		int colcount=sh.getRow(0).getLastCellNum();
		System.out.println(colcount);
		String data[][]=new String[rowcount][colcount];
		
		for(int i=0;i<rowcount;i++) {
			Row row=sh.getRow(i);
			if (row == null || row.getCell(0) == null || row.getCell(0).toString().trim().isEmpty()) {
		        continue;
			}
			for(int j=0;j<colcount;j++)
			{
				Cell cell=row.getCell(j);
				data[i][j]=cell.toString();
			}
		}
		
		return data;
		
	}

	}
	
