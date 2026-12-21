package pom_framework.Selenium_POM;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailsPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//a[@class='a-link-normal s-no-outline']")
	private List<WebElement> productlist;
	
	@FindBy(xpath = "(//a[@id='acrCustomerReviewLink']/span)[1]")
	private WebElement rating;
	
	@FindBy(xpath = "//select[@id='s-result-sort-select']")
	private WebElement sort_dropdown;
	
	@FindBy(xpath = "//div[@id='search']")
	private WebElement click_retore;
	
	@FindBy(xpath = "//div[@id='addToCart_feature_div']/descendant::input[@id='add-to-cart-button']")
	private WebElement addTocart;
	
	//Assertion for product
	@FindBy(xpath = "//div[@id='corePriceDisplay_desktop_feature_div']/descendant::span[@class='apex-basisprice-label']")
	private WebElement assertProductPrice;
	
	@FindBy(xpath = "//h2[@data-testid='ratings-histogram-title']")
	private WebElement CustomerReview;
	
	@FindBy(xpath = "//div[@id='voyagerNorthstarATF']/div/h1")
	private WebElement productdescription;
	
	@FindBy(xpath = "//select[@id='s-result-sort-select']/following-sibling::span/span/descendant::span[text() = 'Avg. Customer Review']")
	private WebElement AssertSort;
	
	@FindBy(xpath = "//div[@id='NATC_SMART_WAGON_CONF_MSG_SUCCESS']/h1")
	private WebElement assertAddToCart;
	
	public ProductDetailsPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	public void productlistPage() throws InterruptedException
	{
        Thread.sleep(2000);
		productlist.get(6).click();
		
		Set<String> ids = driver.getWindowHandles();
		Iterator<String> wids =ids.iterator();
		wids.next();
		String cid = wids.next();
		
		driver.switchTo().window(cid);
	}
	
	public void ratingclick()
	{
		rating.click();
	}
	
	public void sort() 
	{
		
		Set<String> ids = driver.getWindowHandles();
		Iterator<String> wids =ids.iterator();
		String pid = wids.next();
		
		driver.switchTo().window(pid);
		
		wait.until(ExpectedConditions.elementToBeClickable(sort_dropdown));
		Select s = new Select(sort_dropdown);
		s.selectByIndex(3);
	}
	
	public void click_restore()
	{
		click_retore.click();
	}
	
	public void Add_to_cartbutton()
	{
		addTocart.click();
	}
	
	
	//Assertion methods
	public String verifypricedetails()
	{
		String pricetext = assertProductPrice.getText();
		return pricetext;
	}
	
	public String verifycustomerreview()
	{
		String review = CustomerReview.getText();
		return review;
	}
	
	public String verifyproductdetails()
	{
		wait.until(ExpectedConditions.visibilityOf(productdescription));
		String details = productdescription.getText();
		return details;
	}
	
	public String verifysortSelection()
	{
		String assertText = AssertSort.getText();
		return assertText;
	}
	
	public String verifyAddtoCart()
	{
		String atext = assertAddToCart.getText();
		return atext;
		
	}


}
