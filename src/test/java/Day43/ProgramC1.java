package Day43;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ProgramC1 {
	
	@Test
	void execute()
	{
		System.out.println("Execute C1 program");
	}
	@BeforeTest
	void login()
	{
		System.out.println("Execute login");
	}

}
