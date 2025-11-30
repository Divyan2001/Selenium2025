package Day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlinkSSL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true); //accept the ssl certificates for insecure websites
		
      WebDriver driver=new ChromeDriver(options);
		
		driver.get("https://expired.badssl.com/");
		System.out.println("titel of the page"+ driver.getTitle());// after accpeting the privacy error we will get the tile i.e expired.badssl.com

	}

}
