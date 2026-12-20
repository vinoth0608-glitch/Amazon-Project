package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import utility.Base_test;

public class Tc3_Invalid_Credentials extends Base_test {
	
	@Test
	public void invalid_user()
	{
		LoginPage lp = new LoginPage(driver);
		lp.uname_field();
		lp.continue_button();
		
		lp.invalidpass();
		lp.login_button();
		
		
		Assert.assertEquals(lp.IncorrectPassword(), "Your password is incorrect", "Assertion 2 failed");
		
		RegistrationPage rp = new RegistrationPage(driver);
		rp.Back_to_home();
		
		Reporter.log("Invalid password function verify sucessfully");
	}
	
	

}
