package Day41;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		 WebDriver driver=new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india/fixed-deposit-calculator-SBI-BSB001.html?classic=true");
		 driver.manage().window().maximize();
		
		 String filepath=System.getProperty("user.dir")+"\\testdata\\bankData.xlsx";
		
		 int rows=ExcelUtils.getRowCount(filepath,"Sheet1");
		 
		 for(int i=1;i<=rows;i++) 
		 {
			 //read the data from excel
			 
			 String princi=ExcelUtils.getCellData(filepath, filepath, i,0);
			 String RateOfInt=ExcelUtils.getCellData(filepath, filepath, i,1);
			 String per1=ExcelUtils.getCellData(filepath, filepath, i,2);
			 String per2=ExcelUtils.getCellData(filepath, filepath, i,3);
			 String frequency=ExcelUtils.getCellData(filepath, filepath, i,4);
			 
			 String exp_Mvalue=ExcelUtils.getCellData(filepath, filepath, i,5);
			 
			 //Pass the data into application
			  driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(princi);
			  driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(RateOfInt);
			  driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(per1);
			  
			  Select periodDropdown=new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			  periodDropdown.selectByVisibleText(per2);
			  
			  
			  Select FreDrop=new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			  FreDrop.selectByVisibleText(frequency);
			  
			  
			  driver.findElement(By.xpath("//img[@src='https://images.moneycontrol.com/images/mf_revamp/btn_calcutate.gif']")).click();//click on calculate
			  
			  //Validation
			  
			  String act_Mvalue=driver.findElement(By.xpath("//*[@id=\"resp_matval\"]//strong")).getText();
			  
			  if(Double.parseDouble(exp_Mvalue)==Double.parseDouble(act_Mvalue))
			  {
				  System.out.println("Test passed");
				  ExcelUtils.setCellData(filepath, "Sheet1", i,7,"Passed");
				  ExcelUtils.fillGreenColor(filepath, "Sheet1", i,7);
				  
				 }
			  else
			  {
				  System.out.println("Test failed");
				  ExcelUtils.setCellData(filepath, "Sheet1", i,7,"failed");
				  ExcelUtils.fillRedColor(filepath,"Sheet1", i,7);
			  }
			  Thread.sleep(5000);
			  driver.findElement(By.xpath("//img[@class='PL5']")).click();//clearing the data
			 
			
		 }// ending the for loop
		 
       driver.quit();
	}

}
