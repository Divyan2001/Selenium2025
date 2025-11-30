package Day43;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationDemo {

	
	@BeforeTest
	void login()
	{
		System.err.println("this is login");
		
	}
	@AfterTest
	void logout()
	{
		System.err.println("this is logout");
		
	}

	@Test
	void search()
	{
		System.err.println("this is search");
	}
	@Test
	void Advsearch()
	{
		System.err.println("this is Advsearch");
	}
}
