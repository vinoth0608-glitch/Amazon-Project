package pom_framework.Selenium_POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProfilePage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//button[@data-testid='switch-accounts-button']")
	private WebElement Manageprofile;
	
	@FindBy(linkText = ("Manage profile"))
	private WebElement SubManageprofile;
	
	@FindBy(xpath = "(//span[@class='editProfile']/descendant::span)[1]/child::button")
	private WebElement edit;
	
	@FindBy(xpath = "//input[@id='editProfileNameInputId']")
	private WebElement inputname;
	
	@FindBy(xpath = "//span[@id='editProfileContinueButton']//input[@type='submit']")
	private WebElement submit;
	
	public ProfilePage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		PageFactory.initElements(driver, this);
	}
	
	public void Manageprofilebutton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(Manageprofile));
		Manageprofile.click();
	}
	
	public void SubManageProfilebutton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(SubManageprofile));
		SubManageprofile.click();
	}
	
	public void Edit_buttton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(edit));
		edit.click();
	}
	
	public void inputtext()
	{
		wait.until(ExpectedConditions.elementToBeClickable(inputname));
		inputname.clear();
		inputname.sendKeys("Vinz");
	}
	
	public void submit_button()
	{
		submit.click();
		wait.until(ExpectedConditions.invisibilityOf(submit));
	}


}
