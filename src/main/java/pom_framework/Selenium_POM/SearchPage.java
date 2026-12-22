package pom_framework.Selenium_POM;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
		System.out.println("Browser size: "
			    + driver.manage().window().getSize());

			System.out.println("Viewport width: "
			    + ((JavascriptExecutor) driver)
			        .executeScript("return window.innerWidth"));

			System.out.println("Viewport height: "
			    + ((JavascriptExecutor) driver)
			        .executeScript("return window.innerHeight"));
		
	    By categoryLocator = By.xpath(
	        "//a[@aria-label='Apply the filter Men to narrow results']"
	    );

	    System.out.println("========== CATEGORY DEBUG ==========");

	    System.out.println("Current URL: " + driver.getCurrentUrl());

	    System.out.println("Current Title: " + driver.getTitle());

	    List<WebElement> elements =
	        driver.findElements(categoryLocator);

	    System.out.println("Matching elements: " + elements.size());

	    WebElement visibleCategory = null;

	    for (WebElement element : elements)
	    {
	        System.out.println("Displayed: " + element.isDisplayed());
	        System.out.println("Enabled: " + element.isEnabled());
	        System.out.println("Size: " + element.getSize());

	        if (element.isDisplayed() && element.isEnabled())
	        {
	            visibleCategory = element;
	            break;
	        }
	    }

	    if (visibleCategory == null)
	    {
	        throw new RuntimeException(
	            "Men category not found or not visible in Jenkins"
	        );
	    }

	    ((org.openqa.selenium.JavascriptExecutor) driver)
	        .executeScript(
	            "arguments[0].scrollIntoView({block:'center'});",
	            visibleCategory
	        );

	    wait.until(ExpectedConditions
	        .elementToBeClickable(visibleCategory));

	    visibleCategory.click();

	    System.out.println("Men category clicked successfully");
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
