package Day39;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVGElementsHandling {

	
	public static void main(String[] args) throws InterruptedException {

		
     	WebDriver driver=new ChromeDriver();
	 
	    driver.get("https://opensource-demo.orangehrmlive.com");
      	driver.manage().window().maximize();
      	Thread.sleep(2000);
      	
      	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
      	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
      	driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
      	
      	//Absoule xpath
      	//driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[4]/a")).click();
      	
      	//realtive xpath
      	
      	//driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).click();
      	Thread.sleep(2000);
      	//svg elements
      	driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']//*[name()='svg']")).click();
      	
      	driver.findElement(By.xpath("//span[text()=\"Time\"]//*[name()='svg']")).click();
      	
	}
}
	
	
