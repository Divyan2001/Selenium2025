package Day30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleIframe {

	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	      driver.get("https://ui.vision/demo/webtest/frames/");
	      driver.manage().window().maximize();
	      
	      //Frame1
	     WebElement frame1= driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
	     driver.switchTo().frame(frame1);
	      driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
	      
	      driver.switchTo().defaultContent(); //go back mani page
	      
	      WebElement frame2= driver.findElement(By.xpath("//frame[@src='frame_2.html']")); 
		     driver.switchTo().frame(frame2);
		      driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Welcome2");
	      
		      driver.switchTo().defaultContent();//go back mani page
		      
		      WebElement frame3= driver.findElement(By.xpath("//frame[@src='frame_3.html']")); 
			     driver.switchTo().frame(frame3);
			      driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("java");
		      
		      
		      driver.switchTo().frame(0); //switich ifrme useing index
		      
		     WebElement rdButton= driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']"));
		     JavascriptExecutor js=(JavascriptExecutor)driver;
		     js.executeScript("arguments[0].click();", rdButton);
	      
		     driver.switchTo().defaultContent();
		     
		     driver.close();//
		
	}
}
