package Day39;



//link href=https://xyz.com

// https://xyz.com ---> serve--> status code

//status code>=400 -->broken link
//status code<400 -->not a broken link


import java.io.IOException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import sun.net.www.protocol.http.HttpURLConnection;

public class Brokenlink {
	
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true); //accept the ssl certificates for insecure websites
		
      WebDriver driver=new ChromeDriver(options);
      driver.get("http://deadlinkcity.com/");
      driver.manage().window().maximize();
       
       List<WebElement> links= driver.findElements(By.tagName("a"));
       System.out.println("Number of broken links "+links.size());
       
       int numberOfBrokenlinks=0;
       
       for(WebElement linkElement:links)
       {
    	   String hrefattValue=linkElement.getAttribute("href");
    	    
    	   if(hrefattValue==null ||hrefattValue.isEmpty())
    	   {
    		   System.out.println("href attribute value is null or empty, so not possible to check");
    		   continue;
    	   }
    	   //hit url to server
    	   
    	   try 
    	   {
    	    URL linkURL=new URL(hrefattValue);
    	     HttpURLConnection conn=(HttpURLConnection)linkURL.openConnection(); //open connection to the server
    	     conn.connect(); //connect to server sent a request to server
    	   
    	   if(conn.getResponseCode()>=400)
    	   {
    		   System.out.println(hrefattValue+"==> Broken link");
    		   numberOfBrokenlinks++;
    	   }
    	   else
    	   {
    		   System.out.println(hrefattValue+"==>Not a Broken link");
    	   }
    	   }
    	   catch(Exception e)
    	   {
    		   
    	   }
    	   
    	   
       }
       System.out.println("number of broken links==>"+numberOfBrokenlinks);
       

       }
}
