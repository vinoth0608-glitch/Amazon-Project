package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.Base_test;

public class Product_Details extends Base_test{
	@Test
	public void details() throws InterruptedException
	{
		ProductDetailsPage pd = new ProductDetailsPage(driver);
		pd.productlistPage();
		
		//Assertion for Product Price
		Assert.assertEquals(pd.verifypricedetails(), "M.R.P.:", "Price is not Displayed");
		
		pd.ratingclick();
		//Assertion for Customer Review
		Assert.assertEquals(pd.verifycustomerreview(), "Customer reviews", "Customer Review section is not Displayed");
		
		//Assertion for About product
		Assert.assertEquals(pd.verifyproductdetails(), "Product details", "About Item fails to Display");
		
		Reporter.log("Product Price, Customer Review & Description verified sucessfully");
	
		driver.close();

	
	}
}
