package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashboardPage 
{
	private By dashboard=By.xpath("//h6[.='Dashboard']");
	private By profileOPtions=By.xpath("//span[@class='oxd-userdropdown-tab']");
	private By logout=By.xpath("//a[.='Logout']");
	private By pim=By.xpath("//span[.='PIM']");
	private WebDriver driver;
	
	
	public DashboardPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public WebElement getDashboard()
	{
		WebElement dashboardElement=driver.findElement(dashboard);
		return dashboardElement;
	}
	public void clickOptions()
	{
		driver.findElement(profileOPtions).click();
	}

	
	public void clickLogout()
	{
		driver.findElement(logout).click();
	}
	
	public void clickPim()
	{
		driver.findElement(pim).click();
	}
}
