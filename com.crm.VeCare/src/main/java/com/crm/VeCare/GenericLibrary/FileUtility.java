package com.crm.VeCare.GenericLibrary;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	public String readDataFromProperty(String Key) throws IOException {
		FileInputStream f=new FileInputStream("C:\\Users\\likit\\eclipse-workspace\\project\\com.crm.VeCare\\src\\test\\resources\\testData\\ddt.property");
		Properties p=new Properties();
		p.load(f);
		String value=p.getProperty(Key);
		return value;
		
	}
	public String readFromExcelStringValue(String Sheet,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(Ipathconstant.ExcelPath);
		String wb=WorkbookFactory.create(fis).getSheet(Sheet).getRow(row).getCell(cell).getStringCellValue();
		return wb;
	}

}
