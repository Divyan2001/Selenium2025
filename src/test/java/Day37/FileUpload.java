package Day37;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	  WebDriver driver=new ChromeDriver();
	  
	  driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
	  driver.manage().window().maximize();
	  //1) Uploding sigle file with name "self indroduction.txt"
	 /* driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\User\\Documents\\self indroduction.txt");
	  
	if (driver.findElement(By.xpath("//ul[@id=\"fileList\"]/li")).getText().equals("self indroduction.txt"))
	{
		System.out.println("File is successfully uploaded.");
	}
	else
	{
		System.out.println("Upload file is failed.");
	}*/
	  
	  //2)Multiple file uploading
	  
	  String file1="C:\\Users\\\\User\\Documents\\Test1.txt";
	  String file2="C:\\Users\\User\\Documents\\Test2.txt";
	  
	  driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
	 
	 int noUploadedFiles= driver.findElements(By.xpath("//ul[@id=\"fileList\"]/li")).size();
	  //validating number of files uploaded
	 if(noUploadedFiles==2)
	  {
		  System.out.println("All Files are successfully uploaded.");
		}
		else
		{
			System.out.println("Files are not uploaded");
		
	  }
	  
	   //3)Validating the file name
	 if(driver.findElement(By.xpath("//ul[@id=\"fileList\"]/li[1]")).getText().equals("Test1.txt")
			   &&driver.findElement(By.xpath("//ul[@id=\"fileList\"]/li[2]")).getText().equals("Test2.txt") )
{
		 System.out.println("File names are matching");

	} 
	 else
	 {
		 System.out.println("File names are not matching");
	 }
		 
	 }
	  
	  

	}

	
