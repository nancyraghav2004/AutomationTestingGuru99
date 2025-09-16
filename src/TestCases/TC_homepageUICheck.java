package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import WebPages.HomePage;

public class TC_homepageUICheck extends guruParentTC {
	
	 @Test
	  public void TC4_homepageUICheck() {
		  HomePage obj_homepage;
		  obj_homepage = obj_loginpage.checkLoginFunc(mainDriver);
		  boolean result = obj_homepage.checkUI(mainDriver);
		  Assert.assertTrue(result);
	  }
}
