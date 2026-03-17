package productsTC;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class TC01_Verify_all_products_displayed extends BaseTest{
	
	
	@Test
 public void verify_all_products_displayed() throws InterruptedException {
		try {
			
		
		LoginPage lp = new LoginPage(driver);
		ProductsPage pp = new ProductsPage(driver);
	 Thread.sleep(5000);
	
	lp.login("standard_user", "secret_sauce");
	 System.out.println("login successful");
	Thread.sleep(5000);
	String logovalue = lp.applog();
	Assert.assertEquals(logovalue, "Swag Labs","Testcase Passed");
	pp.verify_all_products_displayed();
	
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception is" + e);
		}
	
 }
}