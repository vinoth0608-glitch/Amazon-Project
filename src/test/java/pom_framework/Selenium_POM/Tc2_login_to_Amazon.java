package pom_framework.Selenium_POM;

import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.Base_test;

public class Tc2_login_to_Amazon extends Base_test {
	
	@Test
	public void withVlaidCred()
	{
		HomePage hp = new HomePage(driver);
		hp.howover(driver);
		hp.sign_in();
		
		LoginPage lp = new LoginPage(driver);
		lp.uname_field();
		lp.continue_button();
		
		lp.Paasw_filed();
		lp.login_button();
		
		Reporter.log("Login function verified sucessfully");
	}

}
