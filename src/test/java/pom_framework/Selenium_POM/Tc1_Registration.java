package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.Base_test;

public class Tc1_Registration extends Base_test {
	
	@Test
	public void create_newuser()
	{
		HomePage hp = new HomePage(driver);
		hp.howover(driver);
		
		RegistrationPage rp = new RegistrationPage(driver);
		rp.Start();
		
		rp.Enternewemail();
		rp.New_continue();
		
		rp.Proceed();
		rp.VerifyCreateAccount();
		
		
		//Assertion to confirm new user creation
		Assert.assertEquals(rp.VerifyCreateAccount(), "Create Account", "Not a new user");
		
		 // Continue with manual registration and verification
	    Reporter.log("Registration entry page verified successfully.");
	    
	    rp.Back_to_home();
	}

}
