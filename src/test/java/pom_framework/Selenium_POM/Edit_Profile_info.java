package pom_framework.Selenium_POM;


import org.testng.annotations.Test;
import utility.Base_test;

public class Edit_Profile_info extends Base_test {
	
	@Test
	public void user_profile() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.howover(driver);
		
		ProfilePage pp = new ProfilePage(driver);
		pp.Manageprofilebutton();
		pp.SubManageProfilebutton();
		
		pp.Edit_buttton();
		pp.inputtext();
		pp.submit_button();
		
	}
}
