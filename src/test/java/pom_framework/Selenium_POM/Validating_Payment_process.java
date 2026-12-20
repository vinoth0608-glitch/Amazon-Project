package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.Base_test;

public class Validating_Payment_process extends Base_test {

	@Test
	public void PaymentProcess()
	{
		PaymentPage pp = new PaymentPage(driver);
		pp.moveTo_cart();
		pp.Buy_button();
		
		//Assertions
		Assert.assertEquals(pp.verifyAddress(driver), true, "Delivery address not displayed");
		
		Assert.assertEquals(pp.VerifyPaymentOptions(driver), true, "Payment option is nor displayer");
		
		Assert.assertEquals(pp.verifyOrderReview(), "Review items and shipping", "Failed to display the order summary");
	}
}
