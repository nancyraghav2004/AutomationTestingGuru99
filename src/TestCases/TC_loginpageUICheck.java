package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_loginpageUICheck extends guruParentTC{
	
	@Test
	public void TC2_loginpageUICheck() {
		boolean result = obj_loginpage.checkUI(mainDriver);
		Assert.assertTrue(result);
	}

}
