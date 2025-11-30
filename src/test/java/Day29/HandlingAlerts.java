package Day29;
import java.time.Duration;

import org.openqa.selenium.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
public class HandlingAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver=new ChromeDriver();
         WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10)); //explicit wait
		 driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		 driver.manage().window().maximize();
		 //1)normal alert with ok button
		/*driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		 // driver.switchTo().alert().accept();
		Alert myalert=driver.switchTo().alert();
		 System.out.println(myalert.getText()); 
		// myalert.accept();// close alert using OK */
		 
		 //2)Confirm Ok and cancel
		 driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]")).click();
		 Thread.sleep(5000);
		 //Alert my=mywait.until(ExpectedCondition.class);
		 
		 Alert myalert1=driver.switchTo().alert();
		   myalert1.dismiss(); //close the alert using cancel
		    
		   //3)prompt alert with inbox 
		 //driver.findElement(By.xpath("//button[@onclick=\"jsPrompt()\"]")).click();
		// Alert myalert3=driver.switchTo().alert();
		 
		// myalert3.sendKeys("welcome");
		// myalert3.accept();
	}

}
