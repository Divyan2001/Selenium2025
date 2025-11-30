package Day21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class  redBus { 
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='src']")).click();
		driver.findElement(By.xpath("//input[@id='src']")).sendKeys("Shivamogga");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='dest']")).click();
		driver.findElement(By.xpath("//input[@id='dest']")).sendKeys("Banglore");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//i[@class='sc-cSHVUG NyvQv icon icon-datev2']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("/html[1]/body[1]/section[1]/div[2]/main[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[4]/div[1]/div[2]/div[1]/div[1]/div[3]/div[5]/span[1]/div[1]/span[1]")).click();
		//driver.findElement(By.xpath("/html[1]/body[1]/section[1]/div[2]/main[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[4]/div[1]/div[2]/div[1]/div[1]/div[3]/div[4]/span[1]/div[1]/span[1]")).sendKeys("17-Mar-2025");
		driver.findElement(By.xpath("//button[@id='search_button']")).click();
		//WebElement bustime=driver.findElement(By.xpath("//div[contains(@class,'column-three p-right-10 w-10 fl')][1]"));
		driver.findElement(By.xpath("//li[@id='21335693']//div[contains(@class,'button view-seats fr')][normalize-space()='View Seats']")).click();
	 /* String time=bustime.getText();
	  if(time.contains("23"))
	  {
		  driver.findElement(By.xpath("//li[@id='21335693']//div[contains(@class,'button view-seats fr')][normalize-space()='View Seats']")).click();
	  }*/

}
}

