package Day29;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class HandlinkCheckboxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		 //Select the checkbox
		//driver.findElement(By.xpath("//input[@id=\"sunday\"]")).click();
		 
		 //Select the checkboxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
		
		/*for(int i=0;i<checkboxes.size();i++) //enhanced for loop
		{
			checkboxes.get(i).click();
		
		}*/
		
		/*for(WebElement checkbox:checkboxes)
		{
			checkbox.click();
		}*/
		 
		//Select the checkboxes first 3 
		/*for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}*/
		 
		//select the last checkboxes total 7-3(need to select)=4(starting index)
		for(int i=0;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}
		Thread.sleep(5000);
		
		//unselect checkboxes if the selected
		for(int i=0;i<checkboxes.size();i++)
		{
			if(checkboxes.get(i).isSelected())
			{
				checkboxes.get(i).click();
			}
		}
		 
		
		//driver.close();
 
	}

}
