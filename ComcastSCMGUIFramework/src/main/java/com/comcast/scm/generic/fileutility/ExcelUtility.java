package com.comcast.scm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



/**
 * @author UMANG
 * 
 * This file contains Excel Functions 
 * 1. getDataFromExcel =====> to fetch the data from the excel file.
 * 2. getRowCount ==========> to fetch the last row of the excel file in which data is present
 * 3. setDataIntoExcel =====> to write data into excel sheet
 * 
 */

public class ExcelUtility {
	
	
	/**
	 * This function reads the data from the excel file
	 * 
	 * @param sheetName
	 * @param rowNum
	 * @param cellNum
	 * @return data present in the cell.
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 * 
	 * 
	 */
	public String getDataFromExcel(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis =  new FileInputStream("C:\\Users\\DELL\\git\\repository5\\ComcastSCMGUIFramework\\src\\test\\resources\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		wb.close();
		return data;
	}
	
	/**
	 * 
	 * This function reads the last Row count in which data is present
	 * 
	 * @param sheetName
	 * @return the row count in integer format
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */

	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\eclipse-workspace\\ComcastSCMGUIFramework\\src\\test\\resources\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;
	}
	
	/**
	 * This function writes the data into the excel sheet
	 * 
	 * @param sheetName
	 * @param rowNum
	 * @param cellNum
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	
	
	public void setDataIntoExcel(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\eclipse-workspace\\ComcastSCMGUIFramework\\src\\test\\resources\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\DELL\\eclipse-workspace\\ComcastSCMGUIFramework\\src\\test\\resources\\TestScriptData.xlsx");
		wb.write(fos);
		wb.close();
	}
}
