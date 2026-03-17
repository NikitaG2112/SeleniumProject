package productsTC;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class TC02_Verify_adding_item_to_cart extends BaseTest{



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
String cartvalue = pp.add_item_from_cart(1);
if(cartvalue== "1") {
	System.out.println("Testcase pass");
}

	} catch (Exception e) {
		// TODO: handle exception
		System.out.println("Exception is" + e);
	}

}
}