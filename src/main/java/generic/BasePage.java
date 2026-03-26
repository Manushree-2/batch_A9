package generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pageLayer.AddEmployeePage;
import pageLayer.DashboardPage;
import pageLayer.LoginPage;

public class BasePage 
{
	
	public WebDriver driver;
	public DashboardPage dp;
	public LoginPage lp;
	public AddEmployeePage aep;
	
	
	@BeforeMethod
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		lp=new LoginPage(driver);
		dp=new DashboardPage(driver);
		aep=new AddEmployeePage(driver);
		lp.enterusn("Admin");
		lp.enterpwd("admin123");
		lp.clickloginbtn();
		
	}
	
	@AfterMethod
	public void tearDown()
	{
		dp.clickOptions();
		dp.clickLogout();
		driver.quit();
	}

}
