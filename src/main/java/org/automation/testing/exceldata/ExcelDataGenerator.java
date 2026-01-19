package org.automation.testing.exceldata;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelDataGenerator {
    @DataProvider(name="exx")
    public static Object[][] testDataGenerator() throws IOException {
//        Object[][] data = {{"uname1","Pass1"},{"Uname2","Pass2"},{"Admin","admin123"}};
//        return data;
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\TestData.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet loginSheet=workbook.getSheet("Login");
        int numberOfData = loginSheet.getPhysicalNumberOfRows();
        Object[][] testData = new Object[numberOfData][2]; //2 columns

        for(int i=0;i<numberOfData;i++){
            XSSFRow row = loginSheet.getRow(i);
            XSSFCell username = row.getCell(0);
            XSSFCell password = row.getCell(1);
            testData[i][0] = username.getStringCellValue();
            testData[i][1] = password.getStringCellValue();
        }
        return testData;
    }

    @DataProvider(name="Admin")
    public static Object[][] testDataGeneratorAdmin() throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\TestData.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet loginSheet=workbook.getSheet("Admin");
        int numberOfData = loginSheet.getPhysicalNumberOfRows();
        Object[] testData = new Object[numberOfData]; //2 columns

        for(int i=0;i<numberOfData;i++){
            XSSFRow row = loginSheet.getRow(i);
            XSSFCell systemUsername = row.getCell(0);
//            XSSFCell password = row.getCell(1);
            testData[i] = systemUsername.getStringCellValue();
//            testData[i][1] = password.getStringCellValue();
        }
        return (Object[][]) testData;
    }
}
