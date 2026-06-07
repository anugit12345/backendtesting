package datadrive_testing;

import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility 
{
	String testdataPath="./testData/testData.xlsx";
public String getDataFromExcel(String sheetName, int rowNum, int celnum) throws EncryptedDocumentException, IOException 
{
	FileInputStream fis=new FileInputStream(testdataPath);
	Workbook wb = WorkbookFactory.create(fis);
	System.out.println("c:"+celnum);
	String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celnum).getStringCellValue();
	wb.close();
	return data;
}


public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream(testdataPath);
	Workbook wb = WorkbookFactory.create(fis);
	int rowCount = wb.getSheet(sheetName).getLastRowNum();
	wb.close();
	return rowCount;
}

public void setDataIntoExcel(String sheetName,int rowNum,int celNum) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream(testdataPath);
	Workbook wb = WorkbookFactory.create(fis);
	wb.getSheet(sheetName).getRow(rowNum).createCell(celNum);
	FileOutputStream fos=new FileOutputStream(testdataPath);
	wb.write(fos);
	wb.close();
}
}
