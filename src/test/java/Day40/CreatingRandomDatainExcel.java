package Day40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CreatingRandomDatainExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\Randomcmyfile.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("randomData");
		
		XSSFRow row=sheet.createRow(3);
		XSSFCell cell=row.createCell(4);
		 cell.setCellValue("Welcome");
		 
		 workbook.write(file);
		 
		 workbook.close();
		 file.close();
		 
		 System.out.println("File is created");
		

	}

}
