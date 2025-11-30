package Day43;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ProgramC2 {

	
	
	@Test
	void execute()
	{
		System.out.println("Execute C2 program");
	}
	@AfterTest
	void logout()
	{
		System.out.println("Execute logout");
	}
}
