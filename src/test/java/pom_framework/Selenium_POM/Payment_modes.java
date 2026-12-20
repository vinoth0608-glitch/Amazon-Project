package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.Base_test;

public class Payment_modes extends Base_test {
	
	@Test
	public void Payment_options()
	{
		PaymentPage pp = new PaymentPage(driver);
		pp.upi_method();
		Assert.assertEquals(pp.Verify_UPI(driver), true, "UPI selected");
		
		pp.card_menthod();
		Assert.assertEquals(pp.Verify_cards(driver), true, "Card option not selected");
		
		pp.netbanking_method();
		Assert.assertEquals(pp.Verify_netbanking(driver), true, "Net banking not selected");
		
		pp.EMI_method();
		Assert.assertEquals(pp.Verify_EMI(driver), true, "EMI mode not selected");
	}

}
