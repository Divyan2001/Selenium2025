package Day21;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class webDrivermethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		System.out.println(driver.getTitle()); //get the title of page
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getPageSource());
		MatchException exception=new MatchException("kjhhfkaj", null);
		System.out.println("abcd" + exception);
		System.out.println(driver.getWindowHandle());
		String scnbahs="hsdgajh";
		System.out.println(driver.getWindowHandle());
		 
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set<String> windowids=driver.getWindowHandles();
		System.out.println(windowids);
		
		driver.quit();

	}

}
