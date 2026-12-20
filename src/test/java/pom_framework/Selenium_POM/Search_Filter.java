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
		System.out.println(price);
		
		Reporter.log("Filter functionality verified sucessfully!!");
		
		
	}
}
