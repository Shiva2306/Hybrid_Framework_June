package testcases;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;

public class TC_002_LoginTest extends BaseClass {
	
	
	
	@Test(groups= {"regression", "master"})
	void logintest() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickmyaccount();
		hp.clicklogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.emailID(p.getProperty("email"));
		lp.password(p.getProperty("password"));
		lp.login();
		
		 Thread.sleep(5000);
		 
		 Assert.assertEquals(driver.getTitle(), "My Account");

		
	}

}
