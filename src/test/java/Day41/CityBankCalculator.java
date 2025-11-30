package Day41;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CityBankCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		 WebDriver driver=new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.city.bank/resources/calculators/simple-loan-calculator");
		 driver.manage().window().maximize();
		 
		 String filepath=System.getProperty("user.dir")+"\\testdata\\CitybankData.xlsx";
			
		 int rows=ExcelUtils.getRowCount(filepath,"Sheet1");
		 
		 for(int i=1;i<=rows;i++) 
		 {
			 //read the data from excel
			 
			 String typeOfLoan=ExcelUtils.getCellData(filepath, filepath, i,0);
			 String amount=ExcelUtils.getCellData(filepath, filepath, i,1);
			 String period=ExcelUtils.getCellData(filepath, filepath, i,2);
			 String interest=ExcelUtils.getCellData(filepath, filepath, i,3);
			 
			 
			 String exp_Payment=ExcelUtils.getCellData(filepath, filepath, i,4);
			 
			 //Pass the data into application
			 
			  Select periodDropdown=new Select(driver.findElement(By.xpath("//select[@id='selLoanType']")));
			  periodDropdown.selectByVisibleText(typeOfLoan);
			  
			 driver.findElement(By.xpath("//input[@id='txtAmountBorrowed']")).sendKeys(amount);
			 driver.findElement(By.xpath("//input[@id='selLoanTermLength']")).sendKeys(period);
			 
			 driver.findElement(By.xpath("//input[@id='txtInterestRateSimpleLoan']")).sendKeys(interest + Keys.ENTER);
			 
			 //Validation
			 
			 String act_Payment=driver.findElement(By.xpath(" String exp_Payment")).getText();
			 
			 if(Double.parseDouble(exp_Payment)==Double.parseDouble(act_Payment))
			  {
				  System.out.println("Test passed");
				  ExcelUtils.setCellData(filepath, "Sheet1", i,6,"Passed");
				  ExcelUtils.fillGreenColor(filepath, "Sheet1", i,6);
				  
				 }
			  else
			  {
				  System.out.println("Test failed");
				  ExcelUtils.setCellData(filepath, "Sheet1", i,6,"failed");
				  ExcelUtils.fillRedColor(filepath,"Sheet1", i,6);
			  }
			 
			 Thread.sleep(2000);
			 driver.findElement(By.xpath("//input[@id='txtAmountBorrowed']")).clear();
			 driver.findElement(By.xpath("//input[@id='selLoanTermLength']")).clear();
			 driver.findElement(By.xpath("//input[@id='txtInterestRateSimpleLoan']")).clear();
			 
	
			  }//ending for loop
	}

}
