package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {

	@Test
	void test() 
	{
		
		Assert.assertEquals("XYz", "abc");// failed
		
		Assert.assertNotEquals("XYz", "abc"); //Passed
		
		Assert.assertTrue(true);//pass
		Assert.assertFalse(true);//failed
		
		Assert.fail(); //if we want failed the methods then we can use only thorugh assertion we can do validtaion
	}
}
