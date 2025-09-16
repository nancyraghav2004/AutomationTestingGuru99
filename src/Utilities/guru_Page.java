package Utilities;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class guru_Page {

	public static boolean Title_check(WebDriver driver, String expectedTitle) {
		// TODO Auto-generated method stub
		boolean result = true;
		String actualTitle = driver.getTitle();
		result = expectedTitle.equals(actualTitle);
		return result;	

	}
	
	public static boolean checkUI(WebDriver driver, WebElement element, int time) {
		boolean result = true;
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(time));
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		catch(Exception e) {
			result = false;
		}
		return result;

}
}