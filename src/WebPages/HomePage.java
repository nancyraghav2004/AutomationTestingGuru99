package WebPages;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Utilities.AcessValueFromConfigFile;
import Utilities.guru_Page;

public class HomePage {
	
	@FindBy(linkText="Manager")
	WebElement manager_we;
	
	@FindBy(linkText="New Customer")
	WebElement newCustomer_we;
	
	
	public boolean checkTitle(WebDriver driver) {
		boolean result = true;
		String expectedTitle = AcessValueFromConfigFile.getValues("homepage_title");
		result = guru_Page.Title_check(driver, expectedTitle);
		return result;
	}
	
	public boolean checkUI(WebDriver driver) {
		boolean result = true;
		ArrayList<WebElement> list = new ArrayList<WebElement>();
		list.add(manager_we);
		list.add(newCustomer_we);
		for(int i=0; i<list.size(); i++) {
			result= guru_Page.checkUI(driver, list.get(i), 10);
			if(result ==false) {
				break;
			}
		}
		return result;
	}

}
