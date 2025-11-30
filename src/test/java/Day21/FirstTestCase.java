package Day21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://app.fireflink.com/");
		String title=driver.getTitle();
		System.out.println("title");
		String url=driver.getCurrentUrl();
		System.out.println("url");
		
		/*if (title.equals("FireFlink"))
				{
			
			System.out.println("Passed");
				}
		else
		{
			System.out.println("Failed");
		}*/
		driver.close();
		

	}

}
