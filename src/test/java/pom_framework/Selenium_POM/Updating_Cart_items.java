package pom_framework.Selenium_POM;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.Base_test;

public class Updating_Cart_items extends Base_test {
	
	@Test
	public void updatingcart()
	
	{
		HomePage hp = new HomePage(driver);
		hp.howover(driver);
		hp.sign_in();
		
		LoginPage lp = new LoginPage(driver);
		lp.uname_field();
		lp.continue_button();
		lp.Paasw_filed();
		lp.login_button();
		
		CartPage cp = new CartPage(driver);
		cp.Cart_Page();
		
		// Call method add method
        boolean result = cp.FetchQuantity();

        // Assertion
        Assert.assertTrue(result, "Quantity did not increase by 1");
        
        //Delete item
        cp.delete_item();
        
        //Assert delete text
        Assert.assertEquals(cp.verifyDeleteItem(), true, "Item not removed");
		
	}

}
