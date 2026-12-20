package pom_framework.Selenium_POM;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//a[@id='nav-cart']")
	private WebElement navcartpage;
	
	@FindBy(xpath = "//span[@class='sc-quantity-stepper']/descendant::span[@class='a-icon a-icon-small-add']")
	private WebElement add_Item;
	
	@FindBy(xpath = "//input[@name='quantityBox']")
	private WebElement quantity;
	
	@FindBy(xpath = "//span[@data-action='delete-active']/span/input[@value='Delete']")
	private WebElement delete;
	
	//Assertion for remove item from cart
	@FindBy(xpath = "//div[@class='sc-list-item-removed-msg']/descendant::span[@class='a-size-base'][1]")
	private WebElement assertDelete;

	public CartPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	public void Cart_Page()
	{
		wait.until(ExpectedConditions.elementToBeClickable(navcartpage));
		navcartpage.click();
	}
	
	public boolean FetchQuantity()
	{
		// Get initial quantity
		int before = Integer.parseInt(quantity.getAttribute("value"));
		
		// Wait and click plus button
	    wait.until(ExpectedConditions.elementToBeClickable(add_Item));
	    add_Item.click();
		
		// Wait for quantity update
		wait.until(ExpectedConditions.attributeToBe(quantity, "value", String.valueOf(before + 1)));
		
		// Get updated quantity
		int after = Integer.parseInt(quantity.getAttribute("value"));
		
		System.out.println("After clicking + : " + after);
		
		return after == before+1;
		
	}
	
	public void delete_item()
	{
		delete.click();
	}
	
	//Assertion method for delete item
	public boolean verifyDeleteItem()
	{
		boolean ad = assertDelete.getText().contains("was removed from Shopping Cart.");
		return ad;
	}

}
