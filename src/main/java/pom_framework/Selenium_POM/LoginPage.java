package pom_framework.Selenium_POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage
{
	
    WebDriver driver;
    WebDriverWait wait;
    
    @FindBy(xpath = "//input[@id='ap_email_login']") 
    private WebElement email_mobile;
    
    @FindBy(xpath = "//input[@class='a-button-input']") 
    private WebElement contiu;
    
    @FindBy(xpath = "//input[@type='password']") 
    private WebElement enterpass;
    
    @FindBy(xpath = "//input[@class='a-button-input']") 
    private WebElement login;
    
    //Assertion for invalid credentials
    @FindBy(xpath = "//div[@id='auth-error-message-box']/descendant::div[2]")
    private WebElement VerifyInvaliduser;
    
    public LoginPage(WebDriver driver) 
    {  
    	this.driver = driver; 
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        PageFactory.initElements(driver, this); 
    }
    
    public void uname_field()
    {
    	wait.until(ExpectedConditions.visibilityOf(email_mobile));
    	email_mobile.sendKeys("9738114635");
    }
    
    public void continue_button()
    {
    	contiu.click();
    }
    
    public void Paasw_filed()
    {
    	wait.until(ExpectedConditions.visibilityOf(enterpass));
    	enterpass.sendKeys("Qwerty!2#");
    }
    
    public void login_button()
    {
    	login.click();
    }

    public void invalidpass() 
    {
    	enterpass.sendKeys("Qwerty");
    }
    
  //Assertion method for IncorrectPassword
    public String IncorrectPassword()
    {
    	String invalidpass = VerifyInvaliduser.getText();
    	return invalidpass;
    }

	
	

}
