package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.Base_test;

public class Search_Filter extends Base_test {
	
	@Test
	public void search_filters()
	{
		SearchPage sp = new SearchPage(driver);
		sp.category();
		Assert.assertEquals(sp.VerifyCategory(driver), "Amazon.in: Shoe - Men", "Men category is not selected");
		
		sp.price();
		double price = sp.VerifyProductPrice();
		
		//price assertion
		double min = 1200;
		double max = 10000;
		
		Assert.assertTrue(
	            price >= min && price <= max,
	            "Product price is outside the selected range. Actual price: " + price);
		
		System.out.println("Priduct price is: " +price);
		
		Reporter.log("Filter functionality verified sucessfully!!");
		
		
	}
}
