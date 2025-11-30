package Day34;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDatepicker {
	//Selecting the future month year and date
	static void SelectFutureDate(WebDriver driver,String month,String year,String date) 
	{
		while(true) 
		{
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(currentMonth.equals(month) && currentYear.equals(year))
			{
				break;
			}
			
			//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //Clicking on next getting the exact year
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //Previous 
		}
		
       List<WebElement> allDates=driver.findElements(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//tbody//tr//td//a"));
		
		for(WebElement dt:allDates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
		
	}
	//Selecting the Prevoius month year and date
		static void SelectPreviousDate(WebDriver driver,String month,String year,String date) 
		{
			while(true) 
			{
				String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
				String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
				
				if(currentMonth.equals(month) && currentYear.equals(year))
				{
					break;
				}
				
				
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //Previous 
			}
			
	       List<WebElement> allDates=driver.findElements(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//tbody//tr//td//a"));
			
			for(WebElement dt:allDates)
			{
				if(dt.getText().equals(date))
				{
					dt.click();
					break;
				}
			}
			
		}
	
	/*static void SelectDate(WebDriver driver,String date)
	{
        List<WebElement> allDates=driver.findElements(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//tbody//tr//td//a"));
		
		for(WebElement dt:allDates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
		
	}*/

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//Switch to iframe
		driver.switchTo().frame(0);
		
		//1.Using sendkeys()
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("04/05/2024"); //
		
		//2.Using date picker
		//Expected date
		String year="2023";
		String month="May";
		String date="10";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		SelectFutureDate(driver,month,year,date);
	
		
		/*while(true)  //Selecting the month and year
		{
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(currentMonth.equals(month) && currentYear.equals(year))
			{
				break;
			}
			
			//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //Clicking on next getting the exact year
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //Previous 
		} */
		
		//Select the date
		/*
		List<WebElement> allDates=driver.findElements(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//tbody//tr//td//a"));
		
		for(WebElement dt:allDates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
		*/

	}
	/*public class GetTodaysDate {
	    public static void main(String[] args) {
	        // Get today's date
	        LocalDate today = LocalDate.now();
	        
	        // Print today's date
	        System.out.println("Today's Date: " + today);
	    }
	}
  */
}
