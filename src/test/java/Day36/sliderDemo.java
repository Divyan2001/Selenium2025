package Day36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class sliderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		  
		  driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/#google_vignette");
		  driver.manage().window().maximize();
		  Actions act=new Actions(driver);
		  
		  /*Min slider
		   WebElement min_Slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
		   System.err.println("default location of"+min_Slider.getLocation()); //(59, 250)=x,y
		   
		   Actions act=new Actions(driver);
		   
		   act.dragAndDropBy(min_Slider,100,250).perform();
		   
		   System.err.println("location of after moving "+min_Slider.getLocation());*/
		   
		   //Max slider
		   WebElement max_Slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
		   System.err.println("default location of"+max_Slider.getLocation()); //(545, 257)=a,b
		   
		   act.dragAndDropBy(max_Slider, -100, 257);
		   
		   System.err.println("location of after moving "+max_Slider.getLocation());
		   
		  // driver.close();

}
}