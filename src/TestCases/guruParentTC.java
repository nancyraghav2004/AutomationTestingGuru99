package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import Utilities.AcessValueFromConfigFile;
import WebPages.LoginPage;

public class guruParentTC {
	
	public LoginPage obj_loginpage;

	@BeforeClass
	public void setupConfig() {
		AcessValueFromConfigFile.loadfile();
	}

	public WebDriver mainDriver;

	@BeforeMethod
	public void beforeMethod() {
		String url = AcessValueFromConfigFile.getValues("url");
		String browserName = AcessValueFromConfigFile.getValues("browser");


		if (browserName.equals("chrome")) {
			mainDriver = new ChromeDriver();
		} else {
			System.setProperty("webdriver.edge.driver", "C:\\SELENIUM\\Edge_Driver\\msedgedriver.exe");
			mainDriver = new EdgeDriver();
		}
		mainDriver.manage().window().maximize();
		mainDriver.get(url);

		obj_loginpage = new LoginPage(mainDriver);
	}

	@AfterMethod
	public void afterMethod() {
		mainDriver.quit();
	}

}
