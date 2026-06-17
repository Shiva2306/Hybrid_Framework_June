package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

	
	//Constructor
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locator 
	By fn=By.id("input-firstname");
	By ln=By.id("input-lastname");
	By tel= By.id("input-telephone");
	By pass=By.id("input-password");
	By pass2=By.id("input-confirm");
	By cb=By.xpath("//input[@type='checkbox']");
	By conti=By.xpath("//input[@type='submit']");

	//Action methods
	public void firstname(String f)
	{
		driver.findElement(fn).sendKeys(f);
	}
	
	public void lastname(String l)
	{
		driver.findElement(ln).sendKeys(l);
	}
	
	public void email(String e)
	{
		driver.findElement(By.id("input-email")).sendKeys(e);
	}
	
	public void telephone(String t)
	{
		driver.findElement(tel).sendKeys(t);
	}
	
	public void password(String p)
	{
		driver.findElement(pass).sendKeys(p);
	}
	
	public void confirmpassword(String cp)
	{
		driver.findElement(pass2).sendKeys(cp);
	}
	
	public void checkbox()
	{
		driver.findElement(cb).click();
	}

	public void continuebutton()
	{
		driver.findElement(conti).click();
	}
}
