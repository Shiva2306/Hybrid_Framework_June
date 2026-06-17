package testcases;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.RegistrationPage;

class TC_001_RegTest extends BaseClass {
	 
	
	
	@Test(groups= {"smoke", "master"})
	public void test() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickmyaccount();
		hp.clickRegister();
		
		RegistrationPage rp = new RegistrationPage(driver);
		rp.firstname(randomeString());
		rp.lastname(randomeString());
		rp.email(randomeString()+"@gmail.com");
		rp.telephone(randomeNumber());
		
		String password = randomAlphaNumeric();
		
		rp.password(password);
		rp.confirmpassword(password);
		rp.checkbox();
		rp.continuebutton();
		 Thread.sleep(5000);

		 Assert.assertEquals(driver.getTitle(), "Your Account Has Been Created!");
	}
	
	
	

}
