package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{
	
	//Constructor, Locator, Action methods
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators 
	By ca =By.xpath("//span[text()='My Account']");
	By reglink =By.linkText("Register");
	By login=By.linkText("Login");
	
	//Action methods
	public void clickmyaccount()
	{
		driver.findElement(ca).click();
	}
	
	public void clickRegister()
	{
		driver.findElement(reglink).click();
	}
	
	public void clicklogin()
	{
		driver.findElement(login).click();
	}

}
