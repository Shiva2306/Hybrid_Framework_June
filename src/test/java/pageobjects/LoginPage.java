package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
	
	//Login page - Constructor, Locators, Action methods
	
	//Constructor is a special method which has same name as of class name.
	//Constructor is used to initialize object(instance variable)
	
	//Constructor 
	
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	By email=By.id("input-email");
	By pass=By.id("input-password");
	By log=By.xpath("//input[@type='submit']");
	
	//Action methods
	public void emailID(String e)
	{
		driver.findElement(email).sendKeys(e);
	}
	
	public void password(String p)
	{
		driver.findElement(pass).sendKeys(p);
	}
	
	public void login()
	{
		driver.findElement(log).click();
	}

}
