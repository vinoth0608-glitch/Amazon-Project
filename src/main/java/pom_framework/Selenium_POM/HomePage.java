package pom_framework.Selenium_POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    
	WebDriver driver;
	WebDriverWait wait;

    @FindBy(xpath = "//span[@id='nav-link-accountList-nav-line-1']") 
    private WebElement navigate;
    
    @FindBy(xpath = "//a[@class='nav-action-signin-button']") 
    private WebElement Sign_button;
    
    @FindBy(xpath = "//a[@id='nav-item-signout']") 
    private WebElement Signout_button;
    
    //Search product
    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
    private WebElement search_field;
    
    @FindBy(xpath = "//input[@id='nav-search-submit-button']")
    private WebElement search_button;
    
    
    public HomePage(WebDriver driver) 
    {  
    	this.driver = driver; 
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this); 
    }
    
    public void howover(WebDriver driver)
    {
    	Actions a = new Actions(driver);
    	a.moveToElement(navigate).perform();
    }
    
    public void sign_in()
    {
    	wait.until(ExpectedConditions.elementToBeClickable(Sign_button));
    	Sign_button.click();
    }

    public void signOut()
    {
    	wait.until(ExpectedConditions.elementToBeClickable(Signout_button));
    	Signout_button.click();
    }
    
    //Search methods
    public void enterproduct()
    {
    	search_field.sendKeys("shoe");
    }
    
    public void searchbutton()
    {
    	search_button.click();
    }
    
    //Assertion method for logout
    public String Verifyuserloggedout(WebDriver driver)
    {
    	String title = driver.getTitle();
    	return title;
    }

  //Assertion method for search
    public boolean verifyproductname(WebDriver driver)
    {
    	boolean text = driver.getTitle().contains("shoe");
    	return text;
    }

	
   

}
