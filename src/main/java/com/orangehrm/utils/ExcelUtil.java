package com.orangehrm.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtil {
	private static File file;
	private static FileInputStream fis;
    private static XSSFWorkbook workbook;
    private static XSSFSheet sheet;
    private static XSSFRow row;
    private static XSSFCell cell;
    
    private static String data[][];

    public static void setExcelFile(String excelPath) {
        try {
        	file=new File(excelPath);
        	fis = new FileInputStream(file);

            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheetAt(0);
        } catch (IOException e) {
            System.out.println("❌ Unable to read Excel file: " + e.getMessage());
        }
    }

    public static int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }
    
    public static int getCellCount() {
    	return sheet.getRow(0).getPhysicalNumberOfCells();
    }
    public static String[][] getCellData() {
    	int rows = getRowCount();
    	int cols = getCellCount();
    	data = new String[rows - 1][cols];
    	for(int i=1;i<getRowCount();i++) {
    		for(int j=0;j<getCellCount();j++) {
    			System.out.println(sheet.getRow(i).getCell(j).getStringCellValue());
    			data[i-1][j] = sheet.getRow(i).getCell(j).getStringCellValue(); 
    		}
    	}
    	return data;
    }

    
}
