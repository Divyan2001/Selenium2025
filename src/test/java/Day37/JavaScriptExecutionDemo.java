package Day37;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class JavaScriptExecutionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		 
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		  WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));
      //Passing the text into inputbox alternate of sendkeys()
		  JavascriptExecutor js=(JavascriptExecutor)driver;// JavascriptExecutor js=driver;
		  
		  js.executeScript("arguments[0].setAttribute('value','john')", inputbox); //seding the value to name textfield
		  
		  //Clikcing on element alternate of click()
		 WebElement radiobtn=driver.findElement(By.xpath("//input[@id='male']"));
		  js.executeScript("arguments[0].click()",radiobtn);
		  driver.close();
	}

}
