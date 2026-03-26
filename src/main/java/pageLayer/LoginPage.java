package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage 
{
	private By usn=By.name("username");
	private By pwd=By.name("password");
	private By loginbtn=By.xpath("//button[.=' Login ']");
	private WebDriver driver;
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void enterusn(String text)
	{
		driver.findElement(usn).sendKeys(text);
		
	}

	public void enterpwd(String text)
	{
		driver.findElement(pwd).sendKeys(text);
		
	}
	public void clickloginbtn()
	{
		driver.findElement(loginbtn).click();
		
	}
}
