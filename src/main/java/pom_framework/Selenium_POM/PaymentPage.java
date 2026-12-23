package pom_framework.Selenium_POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath= "//span[@data-action='sc-item-action']/span/span/input[@value='Move to cart']")
	private WebElement movetocart;
	
	@FindBy(xpath ="//span[@id='sc-buy-box-ptc-button']/span/input[@type='submit']")
	private WebElement buybutton;
	
	@FindBy(xpath = "(//div[@class='a-box-inner']/div)[2]/child::div[4]/child::div")
	private WebElement UPI;
	
	@FindBy(xpath = "(//div[@class='a-box-group']/div/child::div/div)[2]/descendant::input[1]")
	private WebElement card;
	
	@FindBy(xpath = "(//div[@class='a-box-inner']/div)[2]/descendant::input[2]")
	private WebElement NetBanking;
	
	@FindBy(xpath = "(//div[@class='a-box-inner']/div)[2]/descendant::input[4]")
	private WebElement EMI;
	
	@FindBy(xpath = "//div[@class='a-box-inner']/fieldset/descendant::input[1]")
	private WebElement coupon;
	
	@FindBy(xpath = "//div[@class='a-row a-spacing-top-small']/input")
	private WebElement EnterCode;
	
	//--------------------------------------------------------------------------------------------------------//
	
	//Assertion for payment process
	@FindBy(xpath ="//a[@id='change-delivery-link']/descendant::span")
	private WebElement address;
	
	@FindBy(xpath ="//div[@id='checkout-paymentOptionPanel']/div/div/h2")
	private WebElement paymentOptions;
	
	@FindBy(xpath ="//div[@id='checkout-itemBlockPanel']/h2")
	private WebElement orderReview;
	
	//Assertion for PaymentModes
	@FindBy(xpath = "(//div[@class='a-box-inner']/div)[2]/div[4]//input[@type='radio']")
	private WebElement UPI_option;
	
	@FindBy(xpath = "(//div[@class='a-box-inner']/div)[2]/descendant::input[@value='SelectableAddCreditCard']")
	private WebElement card_option;
	
	@FindBy(xpath = "(//div[@class='a-box-inner']/div)[2]/descendant::input[@name='ppw-instrumentRowSelection'][2]")
	private WebElement NetBanking_option;
	
	//Rest
	@FindBy(xpath = "//div[@id='nav-tools']/a[@id='nav-cart']")
	private WebElement back_to_cart;
	
	@FindBy(xpath = "//span[@data-feature-id='save-for-later']/span/input[@value='Save for later']")
	private WebElement saveforlater;
	
	public PaymentPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		PageFactory.initElements(driver, this);
	}
	
	public void moveTo_cart()
	{
		wait.until(ExpectedConditions.elementToBeClickable(movetocart));
		movetocart.click();
	}
	
	public void Buy_button()
	{
		wait.until(ExpectedConditions.elementToBeClickable(buybutton));
		buybutton.click();
	}
	
	public void upi_method()
	{
		wait.until(ExpectedConditions.elementToBeClickable(UPI));
		UPI.click();
	}
	
	public void card_menthod()
	{
		wait.until(ExpectedConditions.elementToBeClickable(card));
		card.click();
	}
	
	public void netbanking_method()
	{
		wait.until(ExpectedConditions.elementToBeClickable(NetBanking));
		NetBanking.click();
	}
	
	public void EMI_method()
	{
		wait.until(ExpectedConditions.elementToBeClickable(EMI));
		EMI.click();
	}
	
	public void Coupon_method()
	{
		wait.until(ExpectedConditions.elementToBeClickable(coupon));
		coupon.click();
	}
	
	public void EnterCouponCode()
	{
		EnterCode.sendKeys("AUNNDOWER");
	}
	
	public void backtocart()
	{
		back_to_cart.click();
	}
	
	public void Save_for_later()
	{
		saveforlater.click();
	}
	
	//Assertion Method
	public boolean verifyAddress(WebDriver driver)
	{
		wait.until(ExpectedConditions.elementToBeClickable(address));
		boolean addres = address.isDisplayed();
		return addres;
	}
	
	public boolean VerifyPaymentOptions(WebDriver driver)
	{
		boolean paymentoption = paymentOptions.isDisplayed();
		return paymentoption;
	}
	
	public String verifyOrderReview()
	{
		String review = orderReview.getText();
		return review;
	}
	
	public boolean Verify_UPI(WebDriver driver)
	{
		wait.until(ExpectedConditions.visibilityOf(UPI_option));
		boolean selected1 = UPI_option.isSelected();
		return selected1;
	}
	
	public boolean Verify_cards(WebDriver driver)
	{
		boolean select2 = card.isSelected();
		return select2;
	}
	
	public boolean Verify_netbanking(WebDriver driver)
	{
		boolean select3 = NetBanking_option.isSelected();
		return select3;
	}
	
	public boolean Verify_EMI(WebDriver driver)
	{
		boolean select4 = EMI.isSelected();
		return select4;
	}
	
	public boolean Verify_CouponCode(WebDriver driver)
	{
		boolean selected5 = coupon.isSelected();
		return selected5;
	}

}
