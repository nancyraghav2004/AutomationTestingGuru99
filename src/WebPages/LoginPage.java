package WebPages;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.AcessValueFromConfigFile;
import Utilities.guru_Page;
import Utilities.read_data_excel;

public class LoginPage {
	
	WebDriver driver;
	@FindBy(name="uid")
	WebElement userId_we;
	
	
	@FindBy(name="password")
	WebElement password_we;
	
	@FindBy(name="btnLogin")
	WebElement loginBTN_we;
	
	@FindBy(name="btnReset")
	WebElement resetBTN_we;
		
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean checkTitle(WebDriver driver) {
		boolean result = true;
		String expectedTitle = AcessValueFromConfigFile.getValues("login_title");
		result = guru_Page.Title_check(driver,expectedTitle);
		return result;
	}
	
	public boolean checkUI(WebDriver driver) {
		boolean result = true;
		ArrayList<WebElement> list = new ArrayList<WebElement>();
		list.add(userId_we);
		list.add(password_we);
		list.add(loginBTN_we);
		list.add(resetBTN_we);
		
		for(int i=0; i<list.size(); i++) {
			result = guru_Page.checkUI(driver,list.get(i), 10);
			if(result == false) {
				break;
			}
		}
		return result;

}
	
	public HomePage checkLoginFunc(WebDriver driver) {
		String[] result = read_data_excel.readData();
		HomePage obj_homepage;
		userId_we.sendKeys(result[0]);
		password_we.sendKeys(result[1]);
		loginBTN_we.click();
		
		obj_homepage = PageFactory.initElements(driver, HomePage.class);
		return obj_homepage;
	}
}
