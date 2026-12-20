package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.Base_test;

public class Coupon_Code extends Base_test {
	
	@Test
	public void coupon()
	{
		PaymentPage pp = new PaymentPage(driver);
		pp.Coupon_method();
		pp.EnterCouponCode();
		
		Assert.assertEquals(pp.Verify_CouponCode(driver), true, "Coupon Code not selected");
	}

}
