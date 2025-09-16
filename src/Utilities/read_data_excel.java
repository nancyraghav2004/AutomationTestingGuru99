package Utilities;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;

public class read_data_excel {
	public static String[] readData() {

		String cellUserID = null;
        String cellPassword = null;

		try {
			File file = new File("C:\\Users\\nancy.raghav\\eclipse-workspace\\Capstone_Project\\src\\Resources\\TestData.xlsx");
			FileInputStream file_read = new FileInputStream(file);

			XSSFWorkbook wb = new XSSFWorkbook(file_read);
			XSSFSheet sheet = wb.getSheet("Sheet1");

			// first cell value
			cellUserID = sheet.getRow(1).getCell(0).getStringCellValue();
			cellPassword = sheet.getRow(1).getCell(1).getStringCellValue(); 

			wb.close();
			file_read.close();
		} catch (Exception e) {
			Assert.fail("file not found");
		}
		return new String[]{cellUserID,cellPassword};
	}

}
