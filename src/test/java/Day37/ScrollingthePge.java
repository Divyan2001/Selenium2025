package Day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingthePge {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		 
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		//1) scroll down the page by using pixcel number
		
		 //js.executeScript("window.scrollBy(0,1500)","");
       // System.out.println(js.executeScript("return window.pageYOffset;")); //1500
        
        //2)Scroll down the till th element is visble
        //WebElement ele= driver.findElement(By.xpath("(//strong[normalize-space()='Community poll'])[1]"));
        
       // js.executeScript("arguments[0].scrollIntoView()",ele);
        //System.out.println(js.executeScript("return window.pageYOffset;")); //1872 pixel value
		
		//3)Scroll till end of the page
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;")); //2369 pxcel till end of page
		  Thread.sleep(5000);
        //4)scroll up to initial position
		  
		  js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	        System.out.println(js.executeScript("return window.pageYOffset;")); //0 pixcel
		  
        
        
		driver.close();
        
        
	}
	

}
