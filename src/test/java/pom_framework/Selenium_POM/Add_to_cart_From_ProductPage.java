package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.Base_test;

public class Add_to_cart_From_ProductPage extends Base_test {
	
	@Test
	public void cart() throws InterruptedException
	{
		ProductDetailsPage pd = new ProductDetailsPage(driver);
		pd.productlistPage();
		pd.Add_to_cartbutton();
		
		//Assertion for Add to Cart
		Assert.assertEquals(pd.verifyAddtoCart(), "Added to cart", "Item not added to cart");
	}

}
