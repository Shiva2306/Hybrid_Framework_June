package testcases;




import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;
import utilities.DataProvider1;

public class TC_003_LoginDDT extends BaseClass {
	


	@Test(dataProvider="LoginData", dataProviderClass=DataProvider1.class, groups= {"sanity", "master"})
	public void verify_loginDDT(String email, String password) throws InterruptedException
	{
		
	
		//Home page
			HomePage hp=new HomePage(driver);
			hp.clickmyaccount();
			hp.clicklogin(); //Login link under MyAccount
			 Thread.sleep(5000);

				
			//Login page
			LoginPage lp=new LoginPage(driver);
			lp.emailID(email);
			lp.password(password);
			lp.login(); //Login button
			 Thread.sleep(5000);

			
			 Assert.assertEquals(driver.getTitle(), "My Account");
			 Thread.sleep(5000);


	}

}
