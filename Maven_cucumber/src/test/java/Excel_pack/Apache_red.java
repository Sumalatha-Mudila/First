package Excel_pack;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Apache_red {
	public static void main(String[] args) throws IOException {
	String prjpath = System.getProperty("user.dir");
	FileInputStream fis=new FileInputStream("/home/labuser/Documents/Suma.xlsx");
	XSSFWorkbook wb=new XSSFWorkbook(fis);
	XSSFSheet sheet=wb.getSheet("Sheet1");
	
	System.out.println(sheet.getLastRowNum());
	System.out.println(sheet.getRow(1).getCell(0).getStringCellValue());
	System.out.println(sheet.getRow(1).getCell(1).getStringCellValue());
	System.out.println(sheet.getRow(1).getCell(2).getStringCellValue());
	sheet.getRow(5).createCell(2).setCellValue("FAIL");
	FileOutputStream fout=new FileOutputStream("/home/laduser/Documents/Suma.xlsx");
	wb.write(fout);
	wb.close();
	}
}
