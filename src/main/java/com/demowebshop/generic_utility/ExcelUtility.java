package com.demowebshop.generic_utility;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

public final String excelFilePath = "./src/test/resources/DWS_TestData/RegisterNewUser.xlsx";
	
	public String fetchDataFromSingleCellInExcelFile(String sheetName, int rowNumber, int cellNumber) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream(excelFilePath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		String value = sh.getRow(rowNumber).getCell(cellNumber).getStringCellValue();
		wb.close();
		return value;
	  
  }
}
