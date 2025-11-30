package Day38;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtentionsInRunTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions option=new ChromeOptions();
		 File file=new File("C:\\AutomationExtenstionFiles\\CRX-Extractor-Downloader.crx");
		option.addExtensions(file);
		
		WebDriver driver=new ChromeDriver(option);
		 
		driver.get("https://text-compare.com/");
		
		
				

	}

}
