package com.qa.gorest.utils;

import com.qa.gorest.frameworkExceptions.APIFrameworkException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Sheet;
import java.io.FileInputStream;
import java.util.Objects;

public class ExcelUtils {

    public static Object[][] getSheetTestData(String sheetName){
        Workbook wb;
        FileInputStream ip;
        String filepath = "testData/User.xlsx";
        Object [][] data;
        try{
            ip = new FileInputStream(Objects.requireNonNull(ExcelUtils.class.getClassLoader().getResource(filepath)).getFile());
            wb = WorkbookFactory.create(ip);
            Sheet sheet = wb.getSheet(sheetName);
            data = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
            for(int i=0; i<sheet.getLastRowNum(); i++){
                for(int j=0; j<sheet.getRow(0).getLastCellNum(); j++){
                    data[i][j] = sheet.getRow(i+1).getCell(j).toString();
                }
            }
        } catch (Exception e) {
            throw new APIFrameworkException(e.getMessage());
        }
        return data;
    }
}
