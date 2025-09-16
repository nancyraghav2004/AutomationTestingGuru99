package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import WebPages.HomePage;

public class TC_loginpageFunc extends guruParentTC {
	
	@Test
	  public void TC3_loginpageFunc() {
		  HomePage obj_homepage;
		  obj_homepage = obj_loginpage.checkLoginFunc(mainDriver);
		  boolean result = obj_homepage.checkTitle(mainDriver);
		  Assert.assertTrue(result);
	  }

}
