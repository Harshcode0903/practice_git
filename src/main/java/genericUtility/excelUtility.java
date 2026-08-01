package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelUtility {
	public String getStringCellValueExcelFile(String SheetName, int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/main/resources/testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.close();
		return wb.getSheet(SheetName).getRow(rowIndex).getCell(cellIndex).getStringCellValue();
	}
	
	public boolean getBooleanCellValueExcelFile(String SheetName, int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/main/resources/testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.close();
		return wb.getSheet(SheetName).getRow(rowIndex).getCell(cellIndex).getBooleanCellValue();
	}
     public Date getDateCellValueExcelFile(String SheetName, int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/main/resources/testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.close();
		return wb.getSheet(SheetName).getRow(rowIndex).getCell(cellIndex).getDateCellValue();
	}
	public double getNumericCellValueExcelFile(String SheetName, int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/main/resources/testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.close();
		return  wb.getSheet(SheetName).getRow(rowIndex).getCell(cellIndex).getNumericCellValue();
	}
	public void writedataInExcelFile(String SheetName, int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/main/resources/testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
	
		 wb.getSheet(SheetName).getRow(rowIndex).createCell(cellIndex).setCellValue(value);
		
		FileOutputStream fos=new FileOutputStream("./src/main/resources/testdata/testScriptData.xlsx");
		wb.write(fos);
		wb.close();
	}
	public String getlongCellValueExcelFile(String SheetName, int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/main/resources/testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 DataFormatter formatter = new DataFormatter();

		   

		
		return  formatter.formatCellValue(wb.getSheet(SheetName).getRow(rowIndex).getCell(cellIndex));
	
	}
	
	

}
