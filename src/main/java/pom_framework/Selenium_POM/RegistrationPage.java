package pom_framework.Selenium_POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//a[@class= 'nav-a']")
	private WebElement newuser;
	
	@FindBy(xpath = "//input[@id='ap_email_login']")
	private WebElement newemail;
	
	@FindBy(xpath = "//input[@class='a-button-input']")
	private WebElement Continue_button;
	
	@FindBy(xpath = "//input[@class='a-button-input']")
	private WebElement Procced_button;
	
	@FindBy(xpath = "//a[@class='a-link-nav-icon']/i")
	private WebElement toHomepage;
	
	//Assertion
	@FindBy(xpath = "//form[@name='register']/descendant::h1")
	private WebElement AssertText;
	
	
	public RegistrationPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	

	public void Start()
	{
		wait.until(ExpectedConditions.elementToBeClickable(newuser));
		newuser.click();
	}
	
	public void Enternewemail()
	{
		newemail.sendKeys("fovaf69415@afronewz.com");
	}
	
	public void New_continue()
	{
		Continue_button.click();
	}
	
	public void Proceed()
	{
		Procced_button.click();
	}
	
	public void Back_to_home()
	{
		toHomepage.click();
	}
	
	//Assertion method
	public String VerifyCreateAccount()
	{
		wait.until(ExpectedConditions.visibilityOf(AssertText));
		String text = AssertText.getText();
		return text;
	}

}
