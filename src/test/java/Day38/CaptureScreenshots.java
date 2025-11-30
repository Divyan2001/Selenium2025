package Day38;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshots {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		  
		  driver.get("https://demo.nopcommerce.com/");
		  driver.manage().window().maximize();
		  
		  //1)Take the screenshot of full page
		  
		 /* TakesScreenshot ts=(TakesScreenshot)driver;
		      File sourcefile=ts.getScreenshotAs(OutputType.FILE); //it is taking the screenshot we dont know the location
		    //  File tagetfile=new File("C:\\Users\\User\\eclipse-workspace\\Selenium2025\\Screenshots\\fullpage.png");// mentioned the path where we need to store the screenshot
		      File tagetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png"); // System.getProperty("user.dir") method will find the foled in this project
		      sourcefile.renameTo(tagetfile); //copy the file from source to out destiny folder screenshots
		  */
		  
		  //2)Capture the screenshot of specific section
		  
		  /*WebElement FeaturedProducts=driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		  File sourcefile=FeaturedProducts.getScreenshotAs(OutputType.FILE);
	      File tagetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\featuredProducts.png");
	      sourcefile.renameTo(tagetfile); */
	      
	    //2)Capture the screenshot of specific webelement
	      
	      WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		  File sourcefile=logo.getScreenshotAs(OutputType.FILE);
	      File tagetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\logo.png");
	      sourcefile.renameTo(tagetfile);
	      
	      
	}

}
