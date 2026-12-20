package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.Base_test;

public class Sort_by extends Base_test {
	
	@Test
	public void sort_item()
	{
		ProductDetailsPage pd = new ProductDetailsPage(driver);
		pd.sort();
		
		pd.click_restore();
		
		//Assertion
		Assert.assertEquals(pd.verifysortSelection(), "Avg. Customer Review", "Incorrect Sort");
	}
}
