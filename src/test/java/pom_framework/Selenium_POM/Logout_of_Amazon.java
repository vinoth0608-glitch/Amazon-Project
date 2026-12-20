package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.Base_test;

public class Logout_of_Amazon extends Base_test {
	
	@Test
	public void logout()
	{
		
		HomePage hp = new HomePage(driver);
		hp.howover(driver);
		hp.signOut();
		
		//checking the sign-in appears after logout.
		Assert.assertEquals(hp.Verifyuserloggedout(driver), "Sign in", "Assertion failed");
		
		Reporter.log("Logout function verified sucessfullly");
	}

}
