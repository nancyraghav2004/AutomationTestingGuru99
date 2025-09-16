package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_loginpage_titleCheck extends guruParentTC {
	
	@Test
	  public void TC_1_loginpage_titlecheck() {
		  boolean result = obj_loginpage.checkTitle(mainDriver);
		  Assert.assertTrue(result);
	  }

}

