package pom_framework.Selenium_POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SearchPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//a[@aria-label='Apply the filter Men to narrow results']")
	WebElement select_category;
	
	@FindBy(xpath = "//li[@id='p_36/dynamic-picker-1']/descendant::span[2]")
	WebElement price_filter;
	
	//Assertion for search_items
	@FindBy(xpath = "//span[@class='a-price-whole']")
	WebElement assertPrice;
	
	
	public SearchPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}


	//Search_filter methods
	public void category()
	{
		wait.until(ExpectedConditions.elementToBeClickable(select_category));
		select_category.click();
	}
	
	public void price()
	{
		wait.until(ExpectedConditions.elementToBeClickable(price_filter));
		price_filter.click();
	}
	
	//Assertion method for SearchItems
	public String VerifyCategory(WebDriver driver)
	{
	    wait.until(ExpectedConditions.titleContains("Shoe - Men"));

	    return driver.getTitle();
	}
	
	public double VerifyProductPrice()
	{
		
		wait.until(ExpectedConditions.visibilityOf(assertPrice));
		String wholeprice =  assertPrice.getText();
		wholeprice = wholeprice.replaceAll(",", "");
		
		double actualprice = Double.parseDouble(wholeprice);
		
		return actualprice;
	}
}
