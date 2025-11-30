package Day40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		 
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\testData1.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		XSSFSheet sheet=workbook.getSheet("Sheet1"); // XSSFSheet sheet=workbook.getSheet(0);
		
		 int totalRows=sheet.getLastRowNum();
		 int totalCells=sheet.getRow(0).getLastCellNum();
		 
		 System.out.println("Number of rows: "+totalRows); //5
		 System.out.println("Number of cells: "+totalCells); //4
		 
		 for(int r=0;r<=totalRows;r++)
		 {
			 XSSFRow currentRow=sheet.getRow(r);
			 
			 for(int c=0;c<totalCells;c++)
			 {
				XSSFCell currentCell=currentRow.getCell(c); 
				System.out.println(currentCell.toString()+"\t");
			 }
			 System.out.println();
		 }
		
		workbook.close();
		file.close();
		

	}

}
