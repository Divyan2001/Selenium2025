package Day35;




import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		  
		  driver.get("https://demowebshop.tricentis.com/");
		  driver.manage().window().maximize();
		  
		  WebElement computer=driver.findElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Computers']"));
		  WebElement desktops=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[2]/ul/li[1]/a"));
		  
		  Actions act=new Actions(driver);
		  //act.moveToElement(desktops).moveToElement(desktops).build().perform();
		  
		  act.moveToElement(computer).moveToElement(desktops).perform();

	}

}
