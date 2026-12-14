package com.Practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelFile {

	public static void main(String[] args) throws IOException {
		
		//Create the object of FileInputStream
		FileInputStream fis = new FileInputStream("./src/test/resources/test_specific_data/TestData.xlsx");
		//Create the object of XSSWorkBook
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		//Navigate to Sheet
		XSSFSheet sheet = workbook.getSheet("ResisterUser");
		//Navigate to a Row
		XSSFRow row =sheet.getRow(1);
		//Navigate to Cell
		XSSFCell cell=row.getCell(1);
		//Converting the cell value into String =>
		String cellvalue = cell.getStringCellValue();
		System.out.println(cellvalue);
		
		workbook.close();
		fis.close();
	}

}
