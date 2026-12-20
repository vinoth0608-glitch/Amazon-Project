package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.Base_test;

public class Search_product extends Base_test {
	
	@Test
	public void searching() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.enterproduct();
		hp.searchbutton();
		
		Assert.assertEquals(hp.verifyproductname(driver), true, "Search title not matching");
		
		Reporter.log("Search Function verified sucessfully!!");
	}
	
	
	

}
