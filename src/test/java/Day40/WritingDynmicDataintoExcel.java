package Day40;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynmicDataintoExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\Dynamicmyfile.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("DynamicData");
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter How many rows?");
		int numOfRows=sc.nextInt();
		
		System.out.println("Enter How many cells?");
		int numOfCell=sc.nextInt();
		
		for(int r=0;r<numOfRows;r++)
		{
			XSSFRow currentRow=sheet.createRow(r);
			
			for(int c=0;c<numOfCell;c++)
			{
				XSSFCell cell=currentRow.createCell(c);
				cell.setCellValue(sc.next());
			}
			
		}
		
		workbook.write(file);
        workbook.close();
        file.close();
        
        
        System.out.println("Dynmaic File is created");
	} 
	
	


}
