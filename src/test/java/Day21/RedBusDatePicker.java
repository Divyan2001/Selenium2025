package Day21;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import java.util.List;

	public class RedBusDatePicker {

	    public static void main(String[] args) {
	        // Set up the WebDriver (make sure the ChromeDriver is installed on your system)
	        //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

	        // Initialize Chrome browser
	       // ChromeOptions options = new ChromeOptions();
	        WebDriver driver = new ChromeDriver();

	        try {
	            // Open the RedBus website
	            driver.get("https://www.redbus.in/");

	            // Wait for the date picker to be visible
	          // WebDriverWait wait = new WebDriverWait(driver,20);
	            WebElement datePicker = driver.findElement(By.xpath("//input[@id='onward_cal']"));

	            // Click to open the calendar
	            datePicker.click();

	            // Wait for the calendar to load
	            driver.findElement(By.xpath("//table[@class='rb-monthTable']"));

	            // Get the calendar and all date elements
	            List<WebElement> dates = driver.findElements(By.xpath("//table[@class='rb-monthTable']//td[@class='available']"));

	            // Loop through the available dates and select one (e.g., selecting the first available date)
	            for (WebElement date : dates) {
	                String dateText = date.getText();
	                if (dateText.equals("15")) {  // Change the date to the one you want to select
	                    date.click();
	                    break;
	                }
	            }

	            // Perform other actions as required (e.g., search for buses, etc.)

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            // Close the browser
	            driver.quit();
	        }
	    }
	}


