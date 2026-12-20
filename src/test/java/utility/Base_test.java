package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;


public class Base_test  {
	
	public static WebDriver driver;
	WebDriverWait wait;
	
	@Parameters("browser")
	@BeforeTest
	public void Launch(String select)
	{
		if(select.equals("Chrome"))
		{
			driver = new ChromeDriver();
			driver.get("https://www.amazon.in/");
			driver.manage().window().maximize();
		}
		
		if(select.equals("Edge"))
		{
			driver = new EdgeDriver();
			driver.get("https://www.amazon.in/");
			driver.manage().window().maximize();
		}
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		wait.until(ExpectedConditions.titleContains("Amazon"));
	}
	

}
